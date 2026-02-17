package uberEats.services;

import lombok.AllArgsConstructor;
import uberEats.dao.PaymentDAO;
import uberEats.models.CouponCode;
import uberEats.models.PaymentTransaction;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@AllArgsConstructor
public class PaymentService {

    private final PaymentDAO paymentDAO;

    public String processPayment(String orderId, double amount, String paymentMethod, List<CouponCode> codes) {
        PaymentProcessor processor = PaymentProcessorFactory.getProcessor(paymentMethod);
        String transactionId = UUID.randomUUID().toString();
            paymentDAO.save(PaymentTransaction.builder()
                    .transactionId(transactionId)
                    .amount(amount)
                    .orderId(orderId)
                    .couponCodes(List.of())
                    .paymentMethod(paymentMethod)
                    .build());
        try {
            boolean success = processor.process(amount);
            String finalStatus = success ? "SUCCESS" : "FAILED";
            paymentDAO.updateStatus(transactionId, finalStatus);
        } catch (Exception e) {
            paymentDAO.updateStatus(transactionId, "ERROR");
            throw new RuntimeException("Payment gateway failure", e);
        }
        return transactionId;
    }

    private boolean updatePaymentStatus(String transactionId, String status) {
        paymentDAO.updateStatus(transactionId, status);
        return true;
    }
}
