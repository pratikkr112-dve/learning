package uberEats.models;

public class Payment {
    String id;
    String orderId;
    PaymentType paymentType;
    Double amount;
    String couponCode;
    PaymentStatus paymentStatus;
}
