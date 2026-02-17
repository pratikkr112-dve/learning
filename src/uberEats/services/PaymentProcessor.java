package uberEats.services;

public interface PaymentProcessor {
    boolean process(double amount);
}
