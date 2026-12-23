package parkinglot.model;

import parkinglot.strategy.ParkingFeeStrategy;
public class BikeVehicle extends Vehicle {
    public BikeVehicle(String licensePlate, ParkingFeeStrategy feeStrategy){
        super(licensePlate, "Bike", feeStrategy);
    }
}
