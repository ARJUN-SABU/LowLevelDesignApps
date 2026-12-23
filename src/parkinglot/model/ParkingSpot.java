package parkinglot.model;

public abstract class ParkingSpot {
    private int spotNumber;
    private boolean isOccupied;
    private Vehicle vehicle;
    private String spotType;

    public ParkingSpot(int spotNumber, String spotType){
        this.spotNumber = spotNumber;
        this.spotType = spotType;
    }

    public boolean isSpotOccupied(){
        return isOccupied;
    }

    public abstract boolean canParkVehicle(Vehicle vehicle);

    public void parkVehicle(Vehicle vehicle){
        if(isOccupied){
            System.out.println("Spot is already occupied");
            return;
        }

        if(!canParkVehicle(vehicle)){
            // this canParkVehicle check is not based on if the spot is occupied or not.
            // it checks other logics like is parking of a vehicle allowed in a spot
            // basis the vehicle size, type, etc.
            System.out.println("This spot is not suitable for " + vehicle.getVehicleType());
            return;
        }

        this.vehicle = vehicle;
        this.isOccupied = true;
    }

    public void vacate(){
        if(!isOccupied){
            System.out.println("Spot is already vacant");
            return;
        }

        this.vehicle = null;
        this.isOccupied = false;
    }

    public int getSpotNumber(){
        return this.spotNumber;
    }

    public Vehicle getVehicle(){
        return this.vehicle;
    }

    public String getSpotType(){
        return this.spotType;
    }
}
