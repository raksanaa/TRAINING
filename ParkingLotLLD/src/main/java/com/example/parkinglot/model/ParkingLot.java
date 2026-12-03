package com.example.parkinglot.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ParkingLot {
    private final String name;
    private final String address;
    private final List<ParkingFloor> floors = new ArrayList<>();

    public ParkingLot(String name, String address) {
        this.name = name;
        this.address = address;
    }

    public void addFloor(ParkingFloor floor) { floors.add(floor); }
    public String getName() { return name; }
    public String getAddress() { return address; }
    public List<ParkingFloor> getFloors() { return Collections.unmodifiableList(floors); }
}
