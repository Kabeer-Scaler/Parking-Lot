package com.parkinglot;

import java.util.Objects;

public final class Slot {
    private final String slotId;
    private final SlotType slotType;
    private final int levelNumber;
    private boolean occupied;

    public Slot(String slotId, SlotType slotType, int levelNumber) {
        this.slotId = Objects.requireNonNull(slotId, "slotId must not be null");
        this.slotType = Objects.requireNonNull(slotType, "slotType must not be null");
        this.levelNumber = levelNumber;
        this.occupied = false;
    }

    public String getSlotId() {
        return slotId;
    }

    public SlotType getSlotType() {
        return slotType;
    }

    public int getLevelNumber() {
        return levelNumber;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public boolean canFit(Vehicle vehicle) {
        return slotType.fits(vehicle.getVehicleType());
    }

    public void occupy() {
        if (occupied) {
            throw new IllegalStateException("Slot " + slotId + " is already occupied");
        }
        occupied = true;
    }

    public void release() {
        if (!occupied) {
            throw new IllegalStateException("Slot " + slotId + " is already free");
        }
        occupied = false;
    }

    @Override
    public String toString() {
        return "Slot{" + "slotId='" + slotId + '\'' + ", slotType=" + slotType + ", level=" + levelNumber + ", occupied=" + occupied + '}';
    }
}
