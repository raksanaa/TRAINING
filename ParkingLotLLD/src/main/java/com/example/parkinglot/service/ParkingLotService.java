package com.example.parkinglot.service;

import com.example.parkinglot.model.*;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class ParkingLotService {
    private final ParkingLot parkingLot;
    private final Map<String, Ticket> activeTickets = new HashMap<>();

    public ParkingLotService(ParkingLot parkingLot) {
        this.parkingLot = parkingLot;
    }

    public Ticket parkVehicle(Vehicle vehicle) {
        for (ParkingFloor floor : parkingLot.getFloors()) {
            for (ParkingSpot spot : floor.getSpots()) {
                if (spot.isAvailable() && spot.canFit(vehicle)) {
                    spot.park(vehicle);
                    Ticket ticket = new Ticket(vehicle, spot);
                    activeTickets.put(ticket.getTicketId(), ticket);
                    System.out.println(vehicle.getNumberPlate() + " parked on floor "
                            + floor.getFloorNumber() + ", spot " + spot.getSpotId());
                    return ticket;
                }
            }
        }
        throw new IllegalStateException("No suitable parking spot available");
    }

    public double unparkVehicle(String ticketId) {
        Ticket ticket = activeTickets.remove(ticketId);
        if (ticket == null) throw new IllegalArgumentException("Invalid or already used ticket");

        long minutes = Math.max(1, Duration.between(ticket.getEntryTime(),
                LocalDateTime.now()).toMinutes());
        long hours = (long) Math.ceil(minutes / 60.0);
        double fee = hours * hourlyRate(ticket.getVehicle().getVehicleType());

        ticket.getParkingSpot().removeVehicle();
        return fee;
    }

    private double hourlyRate(VehicleType type) {
        return switch (type) {
            case BIKE -> 10;
            case CAR -> 20;
            case TRUCK -> 30;
        };
    }

    public void displayAvailability() {
        for (ParkingFloor floor : parkingLot.getFloors()) {
            System.out.println("Floor " + floor.getFloorNumber() + ":");
            for (ParkingSpot spot : floor.getSpots()) {
                System.out.println("  " + spot.getSpotId() + " (" + spot.getSpotType()
                        + ") - " + (spot.isAvailable() ? "Available" : "Occupied"));
            }
        }
    }
}
