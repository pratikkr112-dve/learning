package logger;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;

public class AsyncLogger extends AbstractLogger {

    private static final int QUEUE_CAPACITY = 10_000;
    private static final int BATCH_SIZE = 50;
    private static final long FLUSH_INTERVAL_MS = 300;

    private final BlockingQueue<LogEvent> queue = new ArrayBlockingQueue<>(QUEUE_CAPACITY);

    private final Logger delegate;

    public AsyncLogger(Logger delegate) {
        super(null);
        this.delegate = delegate;
        startWorker();
    }

    @Override
    protected void write(String log) {
        boolean accepted = queue.offer(LogEvent.builder().build());

        if (!accepted) {
            delegate.addLog(log);
        }
    }

    private void startWorker() {
        Thread worker = new Thread(() -> {
            List<LogEvent> batch = new ArrayList<>(BATCH_SIZE);

            while (true) {
                try {
                    LogEvent first = queue.poll(FLUSH_INTERVAL_MS, TimeUnit.MILLISECONDS);
                    if (first != null) {
                        batch.add(first);
                        while (batch.size() < BATCH_SIZE && !queue.isEmpty()) {
                            batch.add(queue.poll());
                        }
                    }
                    if (!batch.isEmpty()) {
                        flush(batch);
                        batch.clear();
                    }

                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }, "async-logger-worker");

        worker.setDaemon(true);
        worker.start();
    }

    private void flush(List<LogEvent> batch) {
        for (LogEvent event : batch) {
            delegate.addLog(event.getLog());
        }
    }
}
