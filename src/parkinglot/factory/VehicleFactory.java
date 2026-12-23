package parkinglot.factory;

import parkinglot.model.BikeVehicle;
import parkinglot.model.CarVehicle;
import parkinglot.model.OtherVehicle;
import parkinglot.model.Vehicle;
import parkinglot.strategy.ParkingFeeStrategy;

public class VehicleFactory {
    public static Vehicle createVehicle(String vehicleType, String licensePlate, ParkingFeeStrategy feeStrategy){
        if(vehicleType.equalsIgnoreCase("car")){
            return new CarVehicle(licensePlate, feeStrategy);
        }else if(vehicleType.equalsIgnoreCase("bike")){
            return new BikeVehicle(licensePlate, feeStrategy);
        }else{
            return new OtherVehicle(licensePlate, feeStrategy);
        }
    }
}
