package logger.producer;

import logger.LogProducer;

import java.io.FileWriter;
import java.io.IOException;

public class FileLogProducer implements LogProducer {

    private final FileWriter writer;

    public FileLogProducer(String filePath) throws IOException {
        this.writer = new FileWriter(filePath, true);
    }

    @Override
    public synchronized void send(String destination, String message) {
        try {
            writer.write(message + "\n");
            writer.flush();
        } catch (IOException e) {
            throw new RuntimeException("Failed to write log", e);
        }
    }

    @Override
    public void close() {
        try {
            writer.close();
        } catch (IOException ignored) {}
    }
}

