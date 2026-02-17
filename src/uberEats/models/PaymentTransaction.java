package uberEats.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class PaymentTransaction {

    private String transactionId;

    private String orderId;

    private double amount;

    private String paymentMethod;

    private List<CouponCode> couponCodes;

    private PaymentStatus status;

    private PaymentType type;

    private LocalDateTime createdAt;
}
