package parkinglot.strategy;

import parkinglot.enums.DurationType;

public class BasicHourlyRateStrategy implements ParkingFeeStrategy{
    public double calculateFee(String vehicleType, int duration, DurationType durationType){
        return switch (vehicleType.toLowerCase()) {
            case "car" -> durationType == DurationType.HOURS
                    ? duration * 10.0 // $10 per hour for cars
                    : duration * 24 * 10.0; // convert days into hours first
            case "bike" -> durationType == DurationType.HOURS
                    ? duration * 8.0 // $10 per hour for bikes
                    : duration * 24 * 8.0;
            default -> durationType == DurationType.HOURS
                    ? duration * 15.0
                    : duration * 24 * 15.0;
        };
    }
}
