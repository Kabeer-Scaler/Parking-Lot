package com.parkinglot;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

public final class Main {
    public static void main(String[] args) {
        Map<Integer, List<Slot>> levelSlotMapping = Map.of(
                1, List.of(SlotFactory.createSmallSlot("S1-1", 1), SlotFactory.createMediumSlot("M1-1", 1), SlotFactory.createLargeSlot("L1-1", 1)),
                2, List.of(SlotFactory.createSmallSlot("S2-1", 2), SlotFactory.createMediumSlot("M2-1", 2), SlotFactory.createLargeSlot("L2-1", 2))
        );

        var gates = List.of(new EntryGate(1, "North Gate"), new EntryGate(2, "South Gate"));
        Map<Integer, Map<String, Integer>> gateDistances = Map.of(
                1, Map.of("S1-1", 10, "M1-1", 12, "L1-1", 15, "S2-1", 30, "M2-1", 32, "L2-1", 35),
                2, Map.of("S1-1", 35, "M1-1", 32, "L1-1", 30, "S2-1", 12, "M2-1", 10, "L2-1", 14)
        );

        RateCalculator rateCalculator = new FixedRateCalculator(Map.of(
                SlotType.SMALL, BigDecimal.valueOf(10),
                SlotType.MEDIUM, BigDecimal.valueOf(20),
                SlotType.LARGE, BigDecimal.valueOf(30)
        ));

        ParkingLot parkingLot = ParkingLot.create(
                2,
                levelSlotMapping,
                gates,
                gateDistances,
                new NearestSlotAllocationStrategy(),
                rateCalculator
        );

        Vehicle vehicle = new Vehicle("KA-01-1234", VehicleType.CAR);
        Ticket ticket = parkingLot.park(vehicle, LocalDateTime.now(), SlotType.MEDIUM, 1);
        System.out.println(ticket);

        BigDecimal amount = parkingLot.exit(ticket, LocalDateTime.now().plusHours(3).plusMinutes(20));
        System.out.println("Amount due: " + amount);
        System.out.println(parkingLot.status());
    }
}
