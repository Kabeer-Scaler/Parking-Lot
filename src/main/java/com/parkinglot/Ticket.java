package com.parkinglot;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.UUID;

public final class Ticket {
    private final String ticketId;
    private final Vehicle vehicle;
    private final SlotType requestedSlotType;
    private final int entryGateNumber;
    private final LocalDateTime entryTime;
    private final String slotId;
    private final int levelNumber;

    public Ticket(Vehicle vehicle, SlotType requestedSlotType, int entryGateNumber, LocalDateTime entryTime, String slotId, int levelNumber) {
        this.ticketId = UUID.randomUUID().toString();
        this.vehicle = Objects.requireNonNull(vehicle, "vehicle must not be null");
        this.requestedSlotType = Objects.requireNonNull(requestedSlotType, "requestedSlotType must not be null");
        this.entryGateNumber = entryGateNumber;
        this.entryTime = Objects.requireNonNull(entryTime, "entryTime must not be null");
        this.slotId = Objects.requireNonNull(slotId, "slotId must not be null");
        this.levelNumber = levelNumber;
    }

    public String getTicketId() {
        return ticketId;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public SlotType getRequestedSlotType() {
        return requestedSlotType;
    }

    public int getEntryGateNumber() {
        return entryGateNumber;
    }

    public LocalDateTime getEntryTime() {
        return entryTime;
    }

    public String getSlotId() {
        return slotId;
    }

    public int getLevelNumber() {
        return levelNumber;
    }

    @Override
    public String toString() {
        return "Ticket{" + "ticketId='" + ticketId + '\'' + ", vehicle=" + vehicle + ", requestedSlotType=" + requestedSlotType + ", entryGateNumber=" + entryGateNumber + ", entryTime=" + entryTime + ", slotId='" + slotId + '\'' + ", levelNumber=" + levelNumber + '}';
    }
}
