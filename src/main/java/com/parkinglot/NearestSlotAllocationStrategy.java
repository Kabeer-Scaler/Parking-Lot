package com.parkinglot;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class NearestSlotAllocationStrategy implements SlotAllocationStrategy {
    @Override
    public Optional<Slot> allocate(List<Level> levels,
                                   SlotType requestedSlotType,
                                   int entryGateNumber,
                                   Map<Integer, Map<String, Integer>> gateDistances) {
        Map<String, Integer> distancesForGate = gateDistances.get(entryGateNumber);
        if (distancesForGate == null) {
            throw new IllegalArgumentException("Entry gate " + entryGateNumber + " is not configured");
        }

        return levels.stream()
                .flatMap(level -> level.getSlots().stream())
                .filter(slot -> slot.getSlotType() == requestedSlotType)
                .filter(slot -> !slot.isOccupied())
                .filter(slot -> distancesForGate.containsKey(slot.getSlotId()))
                .min(Comparator.comparingInt(slot -> distancesForGate.get(slot.getSlotId())));
    }
}
