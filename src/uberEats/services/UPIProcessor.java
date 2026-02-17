package uberEats.services;

public class UPIProcessor implements PaymentProcessor {
    public boolean process(double amount) {
        System.out.println("Processing UPI payment of ₹" + amount);
        return true;
    }
}
