package parkinglot.model;

import parkinglot.strategy.ParkingFeeStrategy;

public class CarVehicle extends Vehicle {
    public CarVehicle(String licensePlate, ParkingFeeStrategy feeStrategy){
        super(licensePlate, "Car", feeStrategy);
    }
}
