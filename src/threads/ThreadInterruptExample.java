package threads;

/**
 * Demonstrates different concepts of Thread.interrupt() in Java.
 * Covers:
 * 1. How interrupt flag works.
 * 2. Behavior during sleep() and InterruptedException.
 * 3. Why restoring the flag is important.
 * 4. Higher-level loop with interrupt handling.
 */

public class ThreadInterruptExample {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== 1. Interrupt flag default value ===");
        defaultFlagExample();

        Thread.sleep(3000);

        System.out.println("\n=== 2. Interrupt during sleep() ===");
        interruptDuringSleepExample();

        Thread.sleep(5000);

        System.out.println("\n=== 3. Without restoring interrupt flag ===");
        withoutRestoreExample();

        Thread.sleep(5000);

        System.out.println("\n=== 4. With restoring interrupt flag ===");
        withRestoreExample();

        Thread.sleep(5000);

        System.out.println("\n=== 5. Higher-level usage: Graceful shutdown ===");
        higherLevelExample();
    }

    // 1. Interrupt flag is false by default
    private static void defaultFlagExample() {
        Thread t = new Thread(() -> {
            System.out.println("[DefaultFlag] isInterrupted: " + Thread.currentThread().isInterrupted());
        });
        t.start();
    }

    // 2. Interrupt during sleep() -> throws InterruptedException and clears flag
    private static void interruptDuringSleepExample() throws InterruptedException {
        Thread t = new Thread(() -> {
            try {
                System.out.println("[SleepExample] Going to sleep...");
                Thread.sleep(5000);
                System.out.println("[SleepExample] Woke up normally");
            } catch (InterruptedException e) {
                System.out.println("[SleepExample] Caught InterruptedException, isInterrupted: "
                        + Thread.currentThread().isInterrupted());
            }
        });
        t.start();

        Thread.sleep(1000);
        System.out.println("[SleepExample] Main interrupting thread");
        t.interrupt();
    }

    // 3. Without restoring the interrupt flag after catch
    private static void withoutRestoreExample() throws InterruptedException {
        Thread t = new Thread(() -> {
            while (true) {
                try {
                    System.out.println("[WithoutRestore] Working...");
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println("[WithoutRestore] Caught InterruptedException, NOT restoring flag");
                    // Interrupt flag is cleared here and we do nothing
                }
                if (Thread.currentThread().isInterrupted()) {
                    System.out.println("[WithoutRestore] Detected interrupt -> stopping");
                    break;
                }
            }
        });
        t.start();

        Thread.sleep(2500);
        System.out.println("[WithoutRestore] Main interrupting thread");
        t.interrupt();
    }

    // 4. With restoring the interrupt flag after catch
    private static void withRestoreExample() throws InterruptedException {
        Thread t = new Thread(() -> {
            while (true) {
                try {
                    System.out.println("[WithRestore] Working...");
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println("[WithRestore] Caught InterruptedException, restoring flag");
                    // note flag is cleared when InterruptedException is thrown, this is to prevent losing the interrupt signal and ensuring the loop can terminate and it does not enter infinite loop
                    Thread.currentThread().interrupt(); // restore the flag
                }
                if (Thread.currentThread().isInterrupted()) {
                    System.out.println("[WithRestore] Detected interrupt -> stopping");
                    break;
                }
            }
        });
        t.start();

        Thread.sleep(2500);
        System.out.println("[WithRestore] Main interrupting thread");
        t.interrupt();
        t.join();
    }

    // 5. Higher-level pattern: while (!Thread.currentThread().isInterrupted())
    private static void higherLevelExample() throws InterruptedException {
        Thread t = new Thread(() -> {
            try {
                while (!Thread.currentThread().isInterrupted()) {
                    System.out.println("[HigherLevel] Doing work...");
                    Thread.sleep(1000);
                }
            } catch (InterruptedException e) {
                System.out.println("[HigherLevel] Interrupted during sleep, exiting gracefully");
                Thread.currentThread().interrupt(); // restore for further handling if needed
            }
            System.out.println("[HigherLevel] Cleanup and exit");
        });
        t.start();

        Thread.sleep(3000);
        System.out.println("[HigherLevel] Main interrupting thread");
        t.interrupt();
        t.join();
    }
}

