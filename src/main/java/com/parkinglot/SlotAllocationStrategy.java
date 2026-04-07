package com.parkinglot;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface SlotAllocationStrategy {
    Optional<Slot> allocate(List<Level> levels,
                            SlotType requestedSlotType,
                            int entryGateNumber,
                            Map<Integer, Map<String, Integer>> gateDistances);
}
