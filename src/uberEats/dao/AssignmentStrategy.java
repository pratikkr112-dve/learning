package uberEats.dao;

import uberEats.models.Driver;
import uberEats.models.Order;

import java.util.List;
import java.util.Optional;

public interface AssignmentStrategy {
    Optional<Driver> findPartner(Order order, List<Driver> partners);
}
