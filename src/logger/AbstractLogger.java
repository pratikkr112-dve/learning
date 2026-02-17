package logger;

public abstract class AbstractLogger implements Logger {

    protected final LogLevel logLevel;

    protected AbstractLogger(LogLevel logLevel) {
        this.logLevel = logLevel;
    }

    @Override
    public final void addLog(String log) {
        write(log);
    }

    protected abstract void write(String log);

    @Override
    public void close() {
        // default no-op
    }
}
