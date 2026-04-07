package com.parkinglot;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;

public final class ParkingStatus {
    private final Map<SlotType, Long> availableSlots;

    public ParkingStatus(Map<SlotType, Long> availableSlots) {
        this.availableSlots = Collections.unmodifiableMap(new EnumMap<>(Objects.requireNonNull(availableSlots, "availableSlots must not be null")));
    }

    public Map<SlotType, Long> getAvailableSlots() {
        return availableSlots;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("ParkingStatus:\n");
        availableSlots.forEach((type, count) -> builder.append("  ").append(type).append(" = ").append(count).append("\n"));
        return builder.toString();
    }
}
