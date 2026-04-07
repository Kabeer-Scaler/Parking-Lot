package com.parkinglot;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Level {
    private final int levelNumber;
    private final List<Slot> slots;

    public Level(int levelNumber, List<Slot> slots) {
        this.levelNumber = levelNumber;
        this.slots = List.copyOf(Objects.requireNonNull(slots, "slots must not be null"));
    }

    public int getLevelNumber() {
        return levelNumber;
    }

    public List<Slot> getSlots() {
        return Collections.unmodifiableList(slots);
    }

    public long countAvailableSlotsByType(SlotType slotType) {
        return slots.stream().filter(slot -> !slot.isOccupied() && slot.getSlotType() == slotType).count();
    }
}
