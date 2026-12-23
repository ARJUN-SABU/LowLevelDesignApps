package parkinglot;

import parkinglot.enums.DurationType;
import parkinglot.factory.VehicleFactory;
import parkinglot.model.*;
import parkinglot.strategy.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        List<ParkingSpot> parkingSpots = new ArrayList<>();
        parkingSpots.add(new CarParkingSpot(1));
        parkingSpots.add(new CarParkingSpot(2));
        parkingSpots.add(new BikeParkingSpot(3));
        parkingSpots.add(new BikeParkingSpot(4));

        ParkingLot parkingLot = new ParkingLot(parkingSpots);

        // create fee strategies
        ParkingFeeStrategy basicHourlyRateStrategy = new BasicHourlyRateStrategy();
        ParkingFeeStrategy premiumRateStrategy = new PremiumRateStrategy();

        // create vehicles with factory pattern and supply the fee strategy
        Vehicle car1 = VehicleFactory.createVehicle("Car", "car123", basicHourlyRateStrategy);
        Vehicle bike1 = VehicleFactory.createVehicle("Bike", "bike123", premiumRateStrategy);

        // park the vehicles
        ParkingSpot carSpot = parkingLot.parkVehicle(car1);
        ParkingSpot bikeSpot = parkingLot.parkVehicle(bike1);

        // Exit path. When the vehicles are exiting from the parking....
        Scanner sc = new Scanner(System.in);
        System.out.println("Select payment method...");
        System.out.println("1. Credit Card");
        System.out.println("2. Cash");

        int paymentMethod = sc.nextInt();

        // Process the payment
        if(carSpot != null){
            double carFee = car1.calculateFee(2, DurationType.HOURS);
            PaymentStrategy carPaymentStrategy =  getPaymentStrategy(paymentMethod);
            carPaymentStrategy.processPayment(carFee);
            parkingLot.vacateSpot(carSpot, car1);
        }

        if(bikeSpot != null){
            double carFee = bike1.calculateFee(3, DurationType.HOURS);
            PaymentStrategy bikePaymentStrategy =  getPaymentStrategy(paymentMethod);
            bikePaymentStrategy.processPayment(carFee);
            parkingLot.vacateSpot(bikeSpot, bike1);
        }

        sc.close();
    }

    private static PaymentStrategy getPaymentStrategy(int method){
       switch(method){
            case 1 : return new CreditCardPayment();
           case 2 : return new CashPayment();
           default :
               System.out.println("Invalide choice. Default to credit card payment");
               return new CreditCardPayment();
        }
    }
}
