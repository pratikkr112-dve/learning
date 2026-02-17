//package parking.entity;
//
//import java.time.LocalDateTime;
//
//public enum VehicleType {
//    MOTORCYCLE, COMPACT, LARGE, ELECTRIC
//}
//
//public enum SpotType {
//    MOTORCYCLE, COMPACT, LARGE, EV_CHARGING
//}
//
//public enum SpotStatus {
//    FREE, OCCUPIED, RESERVED, OUT_OF_ORDER
//}
//
//// 1. The Vehicle (Polymorphic inputs)
//public abstract class Vehicle {
//    private String licensePlate;
//    private VehicleType type;
//
//    public Vehicle(String licensePlate, VehicleType type) {
//        this.licensePlate = licensePlate;
//        this.type = type;
//    }
//    public VehicleType getType() { return type; }
//    public String getLicensePlate() { return licensePlate; }
//}
//
//public class Car extends Vehicle {
//    public Car(String plate) { super(plate, VehicleType.COMPACT); }
//}
//
//public class ElectricCar extends Vehicle {
//    public ElectricCar(String plate) { super(plate, VehicleType.ELECTRIC); }
//}
//
//// 2. The Physical Spot
//public class ParkingSpot {
//    private String id;
//    private int floorNumber;
//    private int spotNumber;
//    private SpotType type;
//    private SpotStatus status;
//    private long version; // For Optimistic Locking
//
//    public ParkingSpot(String id, int floor, int number, SpotType type) {
//        this.id = id;
//        this.floorNumber = floor;
//        this.spotNumber = number;
//        this.type = type;
//        this.status = SpotStatus.FREE;
//        this.version = 0;
//    }
//
//    // Business Logic: Can this vehicle physically fit?
//    public boolean canFit(Vehicle vehicle) {
//        if (this.type == SpotType.LARGE) return true; // Large fits everything
//        if (this.type == SpotType.EV_CHARGING) return vehicle.getType() == VehicleType.ELECTRIC;
//        if (this.type == SpotType.COMPACT) return vehicle.getType() == VehicleType.COMPACT || vehicle.getType() == VehicleType.MOTORCYCLE;
//        return this.type == SpotType.MOTORCYCLE && vehicle.getType() == VehicleType.MOTORCYCLE;
//    }
//
//    // Getters and Setters...
//    public String getId() { return id; }
//    public SpotStatus getStatus() { return status; }
//    public void setStatus(SpotStatus status) { this.status = status; }
//    public long getVersion() { return version; }
//    public int getFloorNumber() { return floorNumber; }
//    public int getSpotNumber() { return spotNumber; }
//    public SpotType getType() { return type; }
//}
//
//// 3. The Transaction Ticket
//public class Ticket {
//    private String ticketId;
//    private String spotId;
//    private String licensePlate;
//    private LocalDateTime entryTime;
//    private LocalDateTime exitTime;
//    private double fee;
//
//    public Ticket(String spotId, String licensePlate) {
//        this.ticketId = java.util.UUID.randomUUID().toString();
//        this.spotId = spotId;
//        this.licensePlate = licensePlate;
//        this.entryTime = LocalDateTime.now();
//    }
//    // Getters...
//}