package carParking.models;

import carParking.models.enums.VehicleType;

public class Bike extends Vehicle{

    public Bike(String plate) {
        super(plate);
    }

    public VehicleType getType() {
        return VehicleType.BIKE;
    }
}
