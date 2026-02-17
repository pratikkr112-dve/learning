package uberEats.dao;

import uberEats.models.Driver;

import java.util.List;

public interface DriverDAO {
    List<Driver> findAvailableDrivers();

    void save(Driver driver);

}
