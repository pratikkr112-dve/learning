package logger;

public class Main {

    public static void main(String[] args) throws Exception {

        Logger console = new ConsoleLogger(LogLevel.INFO);
        Logger asyncLogger = new AsyncLogger(console);

        for (int i = 0; i < 10; i++) {
            asyncLogger.addLog("Order processed: " + i);
        }

        Thread.sleep(500); // allow worker to flush
        asyncLogger.close();
    }
}

