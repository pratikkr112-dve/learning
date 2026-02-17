package uberEats.services;

import uberEats.dao.AssignmentStrategy;
import uberEats.models.Driver;
import uberEats.models.Order;
import java.util.List;
import java.util.Optional;
import java.util.Comparator;

public class NearestDriverStrategy implements AssignmentStrategy {

    @Override
    public Optional<Driver> findPartner(Order order, List<Driver> availableDrivers) {
        return availableDrivers.stream()
                .filter(driver -> driver.getStationCode().equals(order.getStationCode()))
                .min(Comparator.comparingDouble(driver ->
                        calculateDistance(order.getLatitude(), order.getLongitude(),
                                driver.getCurrentLat(), driver.getCurrentLng())));
    }

    private double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        return Math.sqrt(Math.pow(lat1 - lat2, 2) + Math.pow(lon1 - lon2, 2));
    }
}
