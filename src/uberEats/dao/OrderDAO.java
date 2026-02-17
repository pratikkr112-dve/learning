package uberEats.dao;

import uberEats.models.Order;

public interface OrderDAO {

    public Order placeOrder(Order order);

    public Order findById(String orderId);

}
