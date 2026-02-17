package carParking.models;

import carParking.models.enums.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class ParkingSpot {

    public int spotId;

    int floodId;

    VehicleType vehicleType;

    private Vehicle parkedVehicle;

    Date occupiedSince;

    public void assignVehicle(Vehicle vehicle) {
        this.parkedVehicle = vehicle;
        this.occupiedSince = new Date();
    }

    public void unparkVehicle() {
        this.parkedVehicle = null;
        this.occupiedSince = null;
    }
}
