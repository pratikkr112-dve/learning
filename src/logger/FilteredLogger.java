package logger;

public class FilteredLogger implements Logger{
    private final Logger delegate;
    private final LogLevel threshold;

    public FilteredLogger(Logger delegate, LogLevel threshold) {
        this.delegate = delegate;
        this.threshold = threshold;
    }

    @Override
    public void addLog(String log) {
        delegate.addLog(log);
    }

    public void addLog(LogLevel level, String log) {
        if (level.isGreaterOrEqual(threshold)) {
            delegate.addLog(log);
        }
    }

    @Override
    public void close() {
        delegate.close();
    }
}
