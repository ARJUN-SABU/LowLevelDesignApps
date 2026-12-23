package parkinglot.model;

import java.util.List;

public class ParkingLot {

    // If in the future multi-floor parking comes into the picture
    // then to extend the current design, ParkingLot will be made up of
    // ParkingFloors and ParkingFloor would be made up of ParkingSpots.
    private List<ParkingSpot> parkingSpots;

    public ParkingLot(List<ParkingSpot> parkingSpots){
        this.parkingSpots = parkingSpots;
    }

    public ParkingSpot findAvailableParkingSpot(Vehicle vehicle){
        for(ParkingSpot spot : parkingSpots){
            if(!spot.isSpotOccupied() && spot.canParkVehicle(vehicle)){
                return spot;
            }
        }
        return null;
    }

    public ParkingSpot parkVehicle(Vehicle vehicle){
        ParkingSpot spot = findAvailableParkingSpot(vehicle);
        if(spot != null){
            spot.parkVehicle(vehicle);
            System.out.println("Vehicle parked successfully in the spot: " + spot.getSpotNumber());
            return spot;
        }
        System.out.println("Sorry no spots are available!");
        return null;
    }

    public void vacateSpot(ParkingSpot spot, Vehicle vehicle){
        if(spot != null && spot.isSpotOccupied() && spot.getVehicle().equals(vehicle)){
            spot.vacate();
            System.out.println(vehicle.getVehicleType() + " vacated the spot: " + spot.getSpotNumber());
        }else{
            System.out.println("Invalid Operation!. Either the spot is already vacant or the vehicle didn't match");
        }
    }

    // we can make this more efficient by keeping a hashmap of spotNumber to parkingSpot
    public ParkingSpot getSpotByNumber(int spotNumber){
        for(ParkingSpot spot : parkingSpots){
            if(spot.getSpotNumber() == spotNumber){
                return spot;
            }
        }
        return null;
    }

    public List<ParkingSpot> getParkingSpots(){
        return this.parkingSpots;
    }
}
