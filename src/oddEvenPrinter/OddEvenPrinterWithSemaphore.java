package oddEvenPrinter;

import java.util.concurrent.Semaphore;

public class OddEvenPrinterWithSemaphore {
    private final int limit;
    private int number = 1;
    private final Semaphore oddSemaphore = new Semaphore(1);
    private final Semaphore evenSemaphore = new Semaphore(0);

    public OddEvenPrinterWithSemaphore(int limit) {
        this.limit = limit;
    }

    public void printOdd() {
        while (number <= limit) {
            try {
                oddSemaphore.acquire();
                if (number > limit) {
                    evenSemaphore.release();
                    break;
                }
                System.out.println(Thread.currentThread().getName() + " - " + number++);
                evenSemaphore.release();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    public void printEven() {
        while (number <= limit) {
            try {
                evenSemaphore.acquire();
                if (number > limit) {
                    oddSemaphore.release();
                    break;
                }
                System.out.println(Thread.currentThread().getName() + " - " + number++);
                oddSemaphore.release();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    public static void main(String[] args) {
        int N = 10;
        OddEvenPrinterWithSemaphore printer = new OddEvenPrinterWithSemaphore(N);

        Thread t1 = new Thread(printer::printOdd, "OddThread");
        Thread t2 = new Thread(printer::printEven, "EvenThread");

        t1.start();
        t2.start();
    }
}
