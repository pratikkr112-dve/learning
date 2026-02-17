package threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class Interrupt {
    public static void main(String[] args) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        Runnable longTask = () -> {
            String threadName = Thread.currentThread().getName();
            try {
                for (int i = 0; i < 10; i++) {
                    System.out.println(threadName + " working on step " + i);
                    Thread.sleep(1000); // Simulate work
                }
            } catch (InterruptedException e) {
                System.out.println(threadName + " was interrupted, cleaning up...");
//                Thread.currentThread().interrupt(); // restore flag if needed
            }
        };

        Future<?> f1 = executor.submit(longTask);
        Future<?> f2 = executor.submit(longTask);
        Future<?> f3 = executor.submit(longTask);

        Thread.sleep(3000); // Let them work for 3 seconds
        System.out.println("Cancelling first task...");
        f1.cancel(true); // Interrupt the thread executing first task

        executor.shutdown();
    }


    public class SleepInterruptExample {
        public static void main(String[] args) throws InterruptedException {
            Thread t = new Thread(() -> {
                try {
                    System.out.println("Sleeping for 10 seconds...");
                    Thread.sleep(10000);
                    System.out.println("Woke up normally");
                } catch (InterruptedException e) {
                    System.out.println("Interrupted during sleep!");
                }
            });

            t.start();
            Thread.sleep(2000); // Let it sleep for 2 seconds
            t.interrupt(); // Interrupt while sleeping
        }
    }
}


