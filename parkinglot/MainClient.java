package org.parkinglot;

public class MainClient {

    public static void main(String[] args) {

        ParkingLot parkingLot = new ParkingLot(2,2,2);

        Vehicle vehicle = new Vehicle(VehicleType.CAR);

        parkingLot.parkVehicle(vehicle);
        parkingLot.parkVehicle(vehicle);
        parkingLot.parkVehicle(vehicle);


    }

}
