package com.example.parkinglot.model;

public class ParkingSpot {
    private final String spotId;
    private final SpotType spotType;
    private Vehicle parkedVehicle;

    public ParkingSpot(String spotId, SpotType spotType) {
        this.spotId = spotId;
        this.spotType = spotType;
    }

    public boolean isAvailable() { return parkedVehicle == null; }

    public boolean canFit(Vehicle vehicle) {
        return switch (vehicle.getVehicleType()) {
            case BIKE -> true;
            case CAR -> spotType == SpotType.COMPACT || spotType == SpotType.LARGE;
            case TRUCK -> spotType == SpotType.LARGE;
        };
    }

    public void park(Vehicle vehicle) {
        if (!isAvailable() || !canFit(vehicle)) {
            throw new IllegalStateException("Spot is occupied or incompatible");
        }
        parkedVehicle = vehicle;
    }

    public void removeVehicle() {
        if (isAvailable()) throw new IllegalStateException("Spot is already empty");
        parkedVehicle = null;
    }

    public String getSpotId() { return spotId; }
    public SpotType getSpotType() { return spotType; }
}
