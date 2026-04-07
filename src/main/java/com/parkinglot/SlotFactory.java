package com.parkinglot;

public final class SlotFactory {
    private SlotFactory() {
        // Prevent instantiation
    }

    public static Slot createSmallSlot(String slotId, int levelNumber) {
        return new Slot(slotId, SlotType.SMALL, levelNumber);
    }

    public static Slot createMediumSlot(String slotId, int levelNumber) {
        return new Slot(slotId, SlotType.MEDIUM, levelNumber);
    }

    public static Slot createLargeSlot(String slotId, int levelNumber) {
        return new Slot(slotId, SlotType.LARGE, levelNumber);
    }
}
