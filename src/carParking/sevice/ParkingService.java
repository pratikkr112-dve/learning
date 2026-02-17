package carParking.sevice;

import carParking.dao.ParkingDAO;
import carParking.models.Floor;
import carParking.models.ParkingSpot;
import carParking.models.Vehicle;

import java.util.PriorityQueue;

public class ParkingService {
    private final ParkingDAO dao;

    public ParkingService(ParkingDAO dao) {
        this.dao = dao; }

    public void park(Vehicle v) {
        for (Floor floor : dao.getFloors()) {
            ParkingSpot spot = floor.parkVehicle(v);
            if (spot != null) {
                dao.updateSpot(spot);
                System.out.println("PARKED: " + v.getType() + " at ID " + spot.getSpotId());
                return;
            }
        }

        System.out.println("FAILED: Parking full for " + v.getType());
    }

    public void unpark(int spotId) {
        ParkingSpot spot = dao.getSpotById(spotId);
        if (spot != null) {
            int floorNum = spot.getSpotId() / 100;
            Floor floor = dao.getFloors().get(floorNum - 1);
            floor.freeSpot(spot);
            dao.updateSpot(spot);
            System.out.println("UNPARKED: Spot " + spotId + " is now free.");
        }
    }
}