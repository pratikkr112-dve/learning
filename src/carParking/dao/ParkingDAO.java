package carParking.dao;

import carParking.models.Floor;
import carParking.models.ParkingSpot;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;

public class ParkingDAO {
    private final List<Floor> floors = new ArrayList<>();
    private final Map<Integer, ParkingSpot> spotLookup = new ConcurrentHashMap<>();

    public ParkingDAO() {
    }

    public void addFloor(Floor floor) {
        floors.add(floor);
        for (ParkingSpot spot : floor.getAllSpots()) {
            spotLookup.put(spot.getSpotId(), spot);
        }
    }

    public List<Floor> getFloors() {
        return Collections.unmodifiableList(floors);
    }

    public ParkingSpot getSpotById(int id) {
        return spotLookup.get(id);
    }

    public void updateSpot(ParkingSpot spot) {

        System.out.println("[DAO] Persisting changes for Spot ID: " + spot.getSpotId());
    }
}
