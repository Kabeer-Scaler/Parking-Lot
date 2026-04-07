package com.parkinglot;

import java.util.Objects;

public final class Vehicle {
    private final String licensePlate;
    private final VehicleType vehicleType;

    public Vehicle(String licensePlate, VehicleType vehicleType) {
        this.licensePlate = Objects.requireNonNull(licensePlate, "licensePlate must not be null");
        this.vehicleType = Objects.requireNonNull(vehicleType, "vehicleType must not be null");
    }

    public String getLicensePlate() {
        return licensePlate;
    }

    public VehicleType getVehicleType() {
        return vehicleType;
    }

    @Override
    public String toString() {
        return licensePlate + " [" + vehicleType + "]";
    }
}
