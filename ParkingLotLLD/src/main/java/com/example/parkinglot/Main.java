package com.example.parkinglot;

import com.example.parkinglot.model.*;
import com.example.parkinglot.service.ParkingLotService;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ParkingFloor groundFloor = new ParkingFloor(1);
        groundFloor.addSpot(new ParkingSpot("G1", SpotType.BIKE));
        groundFloor.addSpot(new ParkingSpot("G2", SpotType.COMPACT));
        groundFloor.addSpot(new ParkingSpot("G3", SpotType.LARGE));

        ParkingFloor firstFloor = new ParkingFloor(2);
        firstFloor.addSpot(new ParkingSpot("F1", SpotType.COMPACT));
        firstFloor.addSpot(new ParkingSpot("F2", SpotType.LARGE));

        ParkingLot lot = new ParkingLot("SECE Parking", "Coimbatore");
        lot.addFloor(groundFloor);
        lot.addFloor(firstFloor);

        ParkingLotService service = new ParkingLotService(lot);

        Vehicle car = new Car("TN38AB1234");
        Ticket ticket = service.parkVehicle(car);
        System.out.println("\nTicket generated: " + ticket);

        System.out.println("\nAvailable spots after parking:");
        service.displayAvailability();

        // Small delay to make the demo parking duration non-zero.
        Thread.sleep(1200);

        double fee = service.unparkVehicle(ticket.getTicketId());
        System.out.println("\nVehicle exited. Parking fee: ₹" + fee);

        System.out.println("\nAvailable spots after exit:");
        service.displayAvailability();
    }
}
