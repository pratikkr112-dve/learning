package carParking.models;

import carParking.models.enums.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

@NoArgsConstructor
@Builder
@Data
public class Floor {

    int floorId;

    int vehiclePerType;
    private final Map<VehicleType, PriorityQueue<ParkingSpot>> spotPool = new HashMap<>();
    private final Map<VehicleType, Object> typeLocks = new HashMap<>();

    public Floor(int floorId, int vehiclePerType) {
        this.floorId = floorId;
        this.vehiclePerType = vehiclePerType;
        for (VehicleType type : VehicleType.values()) {
            spotPool.put(type, new PriorityQueue<>(
                    (a , b) -> Integer.compare(a.getSpotId(), b.getSpotId())));
            typeLocks.put(type, new Object());
            for (int i = 0; i < vehiclePerType; i++) {
                spotPool.get(type).offer(new ParkingSpot(i + 1, floorId, type, null, null));
            }
        }
    }

    public ParkingSpot parkVehicle(Vehicle vehicle) {
        VehicleType type = vehicle.getType();
        synchronized (typeLocks.get(type)) {
           PriorityQueue<ParkingSpot> availableSpots = spotPool.get(type);
           if(availableSpots.isEmpty()) {
               return null;
           }
            ParkingSpot spot = availableSpots.poll();
            spot.assignVehicle(vehicle);
            return spot;
        }
    }

    public void freeSpot(ParkingSpot spot) {
        VehicleType type = spot.getVehicleType();
        synchronized (typeLocks.get(type)) {
            spot.unparkVehicle();
            spotPool.get(type).offer(spot);
        }
    }

    public List<ParkingSpot> getAllSpots() {
        return spotPool.values().stream()
                .flatMap(PriorityQueue::stream)
                .toList();
    }

}
