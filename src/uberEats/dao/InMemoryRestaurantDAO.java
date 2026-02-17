package uberEats.dao;

import uberEats.models.Restaraunt;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryRestaurantDAO implements RestaurantDAO {
    private final Map<String, List<Restaraunt>> storage = new ConcurrentHashMap<>();

    public void addRestaurant(Restaraunt restaurant) {
        storage.computeIfAbsent(restaurant.getStationCode(),
                k -> new ArrayList<>()).add(restaurant);
    }

    public List<Restaraunt> findByStation(String stationCode) {
        return storage.getOrDefault(stationCode, Collections.emptyList());
    }
}
