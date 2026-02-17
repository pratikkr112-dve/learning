package carParking.models;

import carParking.models.enums.VehicleType;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public abstract class Vehicle {
        String licensePlate;
        public abstract VehicleType getType();
}
