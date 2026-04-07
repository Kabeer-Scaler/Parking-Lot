package com.parkinglot;

import java.math.BigDecimal;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.stream.Collectors;

public final class ParkingLot implements ParkingService {
    private final List<Level> levels;
    private final List<EntryGate> gates;
    private final Map<Integer, Map<String, Integer>> gateDistances;
    private final SlotAllocationStrategy allocationStrategy;
    private final RateCalculator rateCalculator;
    private final Map<String, Ticket> activeTickets = new ConcurrentHashMap<>();

    private ParkingLot(List<Level> levels,
                       List<EntryGate> gates,
                       Map<Integer, Map<String, Integer>> gateDistances,
                       SlotAllocationStrategy allocationStrategy,
                       RateCalculator rateCalculator) {
        this.levels = List.copyOf(Objects.requireNonNull(levels, "levels must not be null"));
        this.gates = List.copyOf(Objects.requireNonNull(gates, "gates must not be null"));
        this.gateDistances = deepCopyGateDistances(Objects.requireNonNull(gateDistances, "gateDistances must not be null"));
        this.allocationStrategy = Objects.requireNonNull(allocationStrategy, "allocationStrategy must not be null");
        this.rateCalculator = Objects.requireNonNull(rateCalculator, "rateCalculator must not be null");
    }

    public static ParkingLot create(int numberOfLevels,
                                    Map<Integer, List<Slot>> levelSlotMapping,
                                    Collection<EntryGate> entryGates,
                                    Map<Integer, Map<String, Integer>> gateDistances,
                                    SlotAllocationStrategy allocationStrategy,
                                    RateCalculator rateCalculator) {
        if (numberOfLevels <= 0) {
            throw new IllegalArgumentException("numberOfLevels must be positive");
        }
        Objects.requireNonNull(levelSlotMapping, "levelSlotMapping must not be null");
        Objects.requireNonNull(entryGates, "entryGates must not be null");

        List<Level> levels = levelSlotMapping.entrySet().stream()
                .sorted(Map.Entry.comparingByKey())
                .map(entry -> new Level(entry.getKey(), entry.getValue()))
                .toList();

        if (levels.size() != numberOfLevels) {
            throw new IllegalArgumentException("Expected " + numberOfLevels + " level definitions, but got " + levels.size());
        }

        return new ParkingLot(levels, List.copyOf(entryGates), gateDistances, allocationStrategy, rateCalculator);
    }

    @Override
    public Ticket park(Vehicle vehicle, LocalDateTime entryTime, SlotType requestedSlotType, int entryGateNumber) {
        Objects.requireNonNull(vehicle, "vehicle must not be null");
        Objects.requireNonNull(entryTime, "entryTime must not be null");
        Objects.requireNonNull(requestedSlotType, "requestedSlotType must not be null");

        EntryGate gate = findGate(entryGateNumber)
                .orElseThrow(() -> new IllegalArgumentException("Gate " + entryGateNumber + " is not configured"));

        Optional<Slot> slotOptional = allocationStrategy.allocate(levels, requestedSlotType, gate.getGateNumber(), gateDistances);
        Slot slot = slotOptional.orElseThrow(() -> new IllegalStateException("No available " + requestedSlotType + " slots near gate " + entryGateNumber));

        if (!slot.canFit(vehicle)) {
            throw new IllegalStateException("Vehicle type " + vehicle.getVehicleType() + " cannot fit into slot type " + requestedSlotType);
        }

        slot.occupy();
        Ticket ticket = new Ticket(vehicle, requestedSlotType, gate.getGateNumber(), entryTime, slot.getSlotId(), slot.getLevelNumber());
        activeTickets.put(ticket.getTicketId(), ticket);
        return ticket;
    }

    @Override
    public BigDecimal exit(Ticket ticket, LocalDateTime exitTime) {
        Objects.requireNonNull(ticket, "ticket must not be null");
        Objects.requireNonNull(exitTime, "exitTime must not be null");

        Ticket storedTicket = activeTickets.remove(ticket.getTicketId());
        if (storedTicket == null) {
            throw new IllegalArgumentException("Ticket " + ticket.getTicketId() + " is not active or already closed");
        }

        Slot parkedSlot = findSlot(ticket.getLevelNumber(), ticket.getSlotId())
                .orElseThrow(() -> new IllegalStateException("Parking slot " + ticket.getSlotId() + " cannot be found"));

        parkedSlot.release();
        Duration parkedDuration = Duration.between(ticket.getEntryTime(), exitTime);
        return rateCalculator.calculate(ticket.getRequestedSlotType(), parkedDuration);
    }

    @Override
    public ParkingStatus status() {
        Map<SlotType, Long> availableCount = new LinkedHashMap<>();
        for (SlotType type : SlotType.values()) {
            availableCount.put(type, levels.stream().mapToLong(level -> level.countAvailableSlotsByType(type)).sum());
        }
        return new ParkingStatus(availableCount);
    }

    private Optional<EntryGate> findGate(int gateNumber) {
        return gates.stream().filter(gate -> gate.getGateNumber() == gateNumber).findFirst();
    }

    private Optional<Slot> findSlot(int levelNumber, String slotId) {
        return levels.stream()
                .filter(level -> level.getLevelNumber() == levelNumber)
                .flatMap(level -> level.getSlots().stream())
                .filter(slot -> slot.getSlotId().equals(slotId))
                .findFirst();
    }

    private static Map<Integer, Map<String, Integer>> deepCopyGateDistances(Map<Integer, Map<String, Integer>> original) {
        return original.entrySet().stream()
                .collect(Collectors.toUnmodifiableMap(
                        Map.Entry::getKey,
                        entry -> Map.copyOf(entry.getValue())
                ));
    }
}
