package carParking.models;

import carParking.models.enums.VehicleType;

public class Car extends Vehicle{

    public Car(String plate) {
        super(plate);
    }

    public VehicleType getType() {
        return VehicleType.CAR;
    }
}
