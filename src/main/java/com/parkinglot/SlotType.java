package com.parkinglot;

import java.util.EnumSet;
import java.util.Set;

public enum SlotType {
    SMALL(EnumSet.of(VehicleType.TWO_WHEELER)),
    MEDIUM(EnumSet.of(VehicleType.CAR)),
    LARGE(EnumSet.of(VehicleType.BUS));

    private final Set<VehicleType> supportedVehicleTypes;

    SlotType(Set<VehicleType> supportedVehicleTypes) {
        this.supportedVehicleTypes = supportedVehicleTypes;
    }

    public boolean fits(VehicleType vehicleType) {
        return supportedVehicleTypes.contains(vehicleType);
    }
}
