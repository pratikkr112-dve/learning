package uberEats.dao;

import uberEats.models.PaymentTransaction;

import java.util.List;

public interface PaymentDAO {
    PaymentTransaction save(PaymentTransaction transaction);
    PaymentTransaction findById(String id);
    List<PaymentTransaction> findByOrderId(String orderId);
    void updateStatus(String transactionId, String status);
}
