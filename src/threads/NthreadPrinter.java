package threads;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class NthreadPrinter {
    private final int limit;
    private int current = 1;
    private final Lock lock = new ReentrantLock();
    private final Condition condition = lock.newCondition();

    public NthreadPrinter(int limit) {
        this.limit = limit;
    }

    public void printNumber(int threadId) {
        while (true) {
            try {
                while (current <= limit && current != threadId) {
                    condition.await();
                }
                if (current > limit) {
                    condition.signalAll();
                    break;
                }
                System.out.println(Thread.currentThread().getName() + "-" + current);
                current++;
                condition.signalAll();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            } finally {
            }
        }
    }

    public static void main(String[] args) {
        int N = 10;
        NthreadPrinter printer = new NthreadPrinter(N);

        for (int i = 1; i <= N; i++) {
            int threadId = i;
            new Thread(() -> printer.printNumber(threadId), "Thread-" + threadId).start();
        }
    }
}

