package uberEats.dao;

import uberEats.models.PaymentTransaction;

import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public class InMemoryPaymentDAO implements PaymentDAO {
    private final Map<String, PaymentTransaction> storage = new ConcurrentHashMap<>();

    @Override
    public PaymentTransaction save(PaymentTransaction tx) {
        if (tx.getTransactionId() == null) {
            tx.setTransactionId("TXN-" + UUID.randomUUID().toString().substring(0, 8));
        }
        storage.put(tx.getTransactionId(), tx);
        return tx;
    }

    @Override
    public PaymentTransaction findById(String id) {
        return storage.get(id);
    }

    @Override
    public List<PaymentTransaction> findByOrderId(String orderId) {
        return storage.values().stream()
                .filter(tx -> tx.getOrderId().equals(orderId))
                .collect(Collectors.toList());
    }

    @Override
    public void updateStatus(String id, String status) {
        if (storage.containsKey(id)) {
            storage.get(id).setStatus(status);
        }
    }
}
