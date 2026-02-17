package logger;

public class KafkaLogProducer implements LogProducer {

    private final String bootstrapServers;

    public KafkaLogProducer(String bootstrapServers) {
        this.bootstrapServers = bootstrapServers;
        // In real code: initialize KafkaProducer here
    }

    @Override
    public void send(String topic, String message) {
        // Real world:
        // producer.send(new ProducerRecord<>(topic, message));

        System.out.println(
                "KafkaProducer | servers=" + bootstrapServers +
                        " | topic=" + topic +
                        " | msg=" + message
        );
    }

    @Override
    public void close() {
        // producer.close();
        System.out.println("KafkaProducer closed");
    }
}
