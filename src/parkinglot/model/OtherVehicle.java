package parkinglot.model;

import parkinglot.strategy.ParkingFeeStrategy;



public class OtherVehicle extends Vehicle {
    public OtherVehicle(String licensePlate, ParkingFeeStrategy feeStrategy){
        super(licensePlate, "OtherVehicle", feeStrategy);
    }
}