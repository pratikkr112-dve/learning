package uberEats.services;

import lombok.AllArgsConstructor;
import uberEats.NotificationFactory;
import uberEats.models.FoodItem;
import uberEats.models.Order;
import uberEats.models.OrderStatus;
import uberEats.models.PaymentStatus;

import java.util.List;

@AllArgsConstructor
public class UberEatsService {

    private final OrderService orderService;
    private final PaymentService paymentService;
    private final AssignmentService assignmentService;
    private final NotificationFactory notificationFactory;

    public void fulfillOrder(String pnr, String restaurantId, String stationCode, List<FoodItem> items, double amount,
                             String paymentMethod) {
        System.out.println("--- Starting Fulfillment for PNR: " + pnr + " ---");

        // 1. Create Order in PLACED state
        Order order = orderService.createOrder(pnr, restaurantId, stationCode, items);
        String orderId = order.getOrderId();
        boolean canProceedToAssignment = false;
        String transactionId = "COD_PENDING";

        if ("COD".equalsIgnoreCase(paymentMethod)) {
            System.out.println("COD selected. Order confirmed pending cash collection.");
            orderService.updatePaymentStatus(orderId, "COD", PaymentStatus.PENDING);
            canProceedToAssignment = true;
        } else {
            try {
                transactionId = paymentService.processPayment(orderId, amount, paymentMethod, List.of());
                orderService.updatePaymentStatus(orderId, transactionId, PaymentStatus.APPROVED);
                canProceedToAssignment = true;
            } catch (Exception e) {
                System.out.println("Payment Failed for Method: " + paymentMethod);
                orderService.updateStatus(orderId, OrderStatus.CANCELED);
            }
        }

        if (canProceedToAssignment) {
            System.out.println("Proceeding to Driver Assignment...");
            assignmentService.assignOrderToDriver(orderId);
            orderService.updateStatus(orderId, OrderStatus.PLACED);
            sendUpdate(order, "Order Confirmed! Your meal will meet you at station: " + stationCode);
        }
    }

    private void sendUpdate(Order order, String message) {
        notificationFactory.getNotificationType("SMS").send(message, order.getPnr());
    }
}