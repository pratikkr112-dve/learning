package logger;

public class ConsoleLogger extends AbstractLogger {

    public ConsoleLogger(LogLevel logLevel) {
        super(logLevel);
    }

    @Override
    protected void write(String log) {
        System.out.println("[" + logLevel + "] " + log);
    }
}
