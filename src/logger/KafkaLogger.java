package logger;

public class KafkaLogger extends AbstractLogger {

    private final LogProducer producer;
    private final String topic;

    public KafkaLogger(LogLevel level, LogProducer producer, String topic) {
        super(level);
        this.producer = producer;
        this.topic = topic;
    }

    @Override
    protected void write(String log) {
        String msg = "[" + logLevel + "] " + log;
        producer.send(topic, msg);
    }

    @Override
    public void close() {
        producer.close();
    }
}
