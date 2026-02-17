package uberEats.dao;

import uberEats.models.Driver;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryDriverDAO implements DriverDAO {

     private final Map<String, Driver> storage = new ConcurrentHashMap<>();

     public void addDriver(Driver driver) {
         storage.put(driver.getId(), driver);
     }

     public Driver findById(String id) {
         return storage.get(id);
     }

    public List<Driver> findAvailableDrivers() {
         return storage.values().stream().filter(Driver::isAvailable).toList();
     }

    public void save(Driver driver) {
            storage.put(driver.getId(), driver);
    }

}
