package parkinglot.model;

public class BikeParkingSpot extends ParkingSpot{

    public BikeParkingSpot(int spotNumber){
        super(spotNumber, "Bike");
    }

    public boolean canParkVehicle(Vehicle vehicle){
        return vehicle.getVehicleType().equalsIgnoreCase("bike");
    }
}