package logger;

public interface LogProducer {

    void send(String destination, String message);

    void close();
}
