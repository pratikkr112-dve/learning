package uberEats.dao;

import uberEats.models.Order;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryOrderDAO  implements OrderDAO{

    private Map<String, Order> storage = new ConcurrentHashMap<>();

    public Order placeOrder(Order order) {
        storage.put(order.getOrderId(), order);
        return order;
    }

    public Order findById(String id) {
        return storage.get(id);
    }

    public List<Order> findByUser(String userId) {
        return storage.values().stream()
                .filter(o -> o.userId.equals(userId))
                .toList();
    }
}
