package org.parkinglot;

import java.util.ArrayList;
import java.util.List;

public class ParkingLot {

    List<BikeSpot> bikeSpots = new ArrayList<>();
    List<LargeSpot> largeSpots = new ArrayList<>();
    List<CompactSpot> compactSpots = new ArrayList<>();

    int freeBikeSpots;
    int freeLargeSpots;
    int freeCompactSpots;

    public ParkingLot(int freeBikeSpots, int freeLargeSpots, int freeCompactSpots) {
        this.freeBikeSpots = freeBikeSpots;
        this.freeLargeSpots = freeLargeSpots;
        this.freeCompactSpots = freeCompactSpots;
    }

    //Parking Vehicle

    public void parkVehicle(Vehicle vehicle){
        System.out.println("We are about to park the vehicle: " + vehicle.getVehicleType());

        if(vehicle.getVehicleType().equals(VehicleType.TRUCK)){
            if(freeCompactSpots > 0){
                parkYourLargeVehicle(vehicle);
            } else {
                System.out.println("Sorry all large spots are full");
            }
        } else if (vehicle.getVehicleType().equals(VehicleType.CAR)) {
            if(freeCompactSpots > 0){
                parkYourCompactVehicle(vehicle);
            } else if (freeLargeSpots > 0){
                parkYourLargeVehicle(vehicle);
            } else {
                System.out.println("Sorry all large spots are full");
            }
        } else if (vehicle.getVehicleType().equals(VehicleType.BIKE)) {
            if(freeBikeSpots > 0){
                parkYourBikeVehicle(vehicle);
            } else if (freeLargeSpots > 0){
                parkYourLargeVehicle(vehicle);
            } else if(freeCompactSpots > 0) {
                parkYourCompactVehicle(vehicle);
            } else {
                System.out.println("Sorry all large spots are full");
            }

        }

    }

    public void parkYourLargeVehicle(Vehicle vehicle) {
        LargeSpot largeSpot = new LargeSpot(ParkingSpotType.LARGE);
        largeSpot.setFree(false);
        largeSpot.setVehicle(vehicle);
        vehicle.setParkingSpot(largeSpot);

        System.out.println("We have successfully parked your " + vehicle.getVehicleType() + " vehicle..");
        freeLargeSpots--;
    }

    public void parkYourCompactVehicle(Vehicle vehicle) {
        CompactSpot compactSpot = new CompactSpot(ParkingSpotType.COMPACT);
        compactSpot.setFree(false);
        compactSpot.setVehicle(vehicle);
        vehicle.setParkingSpot(compactSpot);

        System.out.println("We have successfully parked your " + vehicle.getVehicleType() + " vehicle..");
        freeCompactSpots--;
    }

    public void parkYourBikeVehicle(Vehicle vehicle) {
        BikeSpot bikeSpot = new BikeSpot(ParkingSpotType.BIKE);
        bikeSpot.setFree(false);
        bikeSpot.setVehicle(vehicle);
        vehicle.setParkingSpot(bikeSpot);

        System.out.println("We have successfully parked your " + vehicle.getVehicleType() + " vehicle..");
        freeBikeSpots--;
    }

    //Un-parking Vehicle

    public  void unparkVehicle(Vehicle vehicle){
        System.out.println("We are about to un park the vehicle: " + vehicle.getVehicleType());

        ParkingSpot parkingSpot = vehicle.getParkingSpot();
        parkingSpot.setFree(true);

        if(vehicle.getVehicleType().equals(VehicleType.TRUCK)){
            if(compactSpots.remove(vehicle)){
                System.out.println("We have successfully removed the vehicle..");
                freeCompactSpots++;
            } else {
                System.out.println("You dont have vehicle at tis parking lot");
            }
        } else if (vehicle.getVehicleType().equals(VehicleType.CAR)) {
            if(largeSpots.remove(vehicle)){
                System.out.println("We have successfully removed the vehicle..");
                freeLargeSpots++;
            } else {
                System.out.println("You dont have vehicle at tis parking lot");
            }
        } else if (vehicle.getVehicleType().equals(VehicleType.BIKE)) {
            if(bikeSpots.remove(vehicle)){
                System.out.println("We have successfully removed the vehicle..");
                freeBikeSpots++;
            } else {
                System.out.println("You dont have vehicle at tis parking lot");
            }
        }

    }
}
