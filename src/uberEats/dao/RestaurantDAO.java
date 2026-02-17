package uberEats.dao;

import uberEats.models.Restaraunt;
import java.util.List;

public interface RestaurantDAO {

    void addRestaurant(Restaraunt restaurant);

    List<Restaraunt> findByStation(String stationCode);
}
