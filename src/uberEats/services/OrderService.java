package uberEats.services;

import lombok.AllArgsConstructor;
import uberEats.dao.OrderDAO;
import uberEats.models.FoodItem;
import uberEats.models.Order;
import uberEats.models.OrderStatus;
import uberEats.models.PaymentStatus;

import java.util.List;
import java.util.UUID;

@AllArgsConstructor
public class OrderService {

    private final OrderDAO orderDAO;

    public Order getOrderById(String orderId) {
      return orderDAO.findById(orderId);
    }

    public Order createOrder(String pnr, String restaurantId, String stationCode, List<FoodItem> items) {
        Order order = Order.builder()
                .orderId("ORD-" + UUID.randomUUID().toString().substring(0, 8))
                .pnr(pnr)
                .restarauntId(restaurantId)
                .stationCode(stationCode)
                .foodItemList(items)
                .status(OrderStatus.CONFIRMED)
                .build();

        return orderDAO.placeOrder(order);
    }

    public void updatePaymentStatus(String orderId, String paymentId, PaymentStatus paymentStatus) {
        Order order = orderDAO.findById(orderId);
        if (order != null) {
            order.setPaymentId(paymentId);
            order.setPaymentStatus(paymentStatus);
        }
    }

    public void updateStatus(String orderId, OrderStatus status) {
        Order order = orderDAO.findById(orderId);
        if (order != null) {
            order.setStatus(status);
        }
    }
}
