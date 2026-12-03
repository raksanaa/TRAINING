package com.example.parkinglot.model;

public abstract class Vehicle {
    private final String numberPlate;
    private final VehicleType vehicleType;

    protected Vehicle(String numberPlate, VehicleType vehicleType) {
        if (numberPlate == null || numberPlate.isBlank()) {
            throw new IllegalArgumentException("Vehicle number plate cannot be empty");
        }
        this.numberPlate = numberPlate;
        this.vehicleType = vehicleType;
    }

    public String getNumberPlate() { return numberPlate; }
    public VehicleType getVehicleType() { return vehicleType; }
}
