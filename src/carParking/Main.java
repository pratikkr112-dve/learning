package carParking;

import carParking.dao.ParkingDAO;
import carParking.models.Bike;
import carParking.models.Car;
import carParking.models.Vehicle;
import carParking.sevice.ParkingService;

public class Main {
    public static void main(String[] args) {
        ParkingDAO dao = new ParkingDAO();
        ParkingService service = new ParkingService(dao);

        // Simulation
        Vehicle myCar = new Car("KA-01-1234");
        service.park(myCar);

        Vehicle myBike = new Bike("KA-05-9999");
        service.park(myBike);

        service.unpark(100); // Unparks the first car
    }
}
