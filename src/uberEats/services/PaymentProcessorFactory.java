package uberEats.services;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class PaymentProcessorFactory {
    private static final Map<String, PaymentProcessor> PROCESSOR_REGISTRY = new ConcurrentHashMap<>();
    static {
        PROCESSOR_REGISTRY.put("UPI", new UPIProcessor());
    }

    public static PaymentProcessor getProcessor(String method) {
        if (method == null) throw new IllegalArgumentException("Method cannot be null");
        PaymentProcessor processor = PROCESSOR_REGISTRY.get(method.toUpperCase());
        if (processor == null) {
            throw new UnsupportedOperationException("No processor found for: " + method);
        }

        return processor;
    }
}
