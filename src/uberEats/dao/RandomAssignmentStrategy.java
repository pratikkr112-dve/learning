package uberEats.dao;

import uberEats.DeliveryPartner;
import uberEats.models.Driver;
import uberEats.models.Order;

import java.util.List;
import java.util.Optional;

public class RandomAssignmentStrategy implements AssignmentStrategy {
    @Override
    public  Optional<Driver> findPartner(Order order, List<Driver> partners) {
        return partners.stream().filter(Driver::isAvailable).findAny();
    }
}
