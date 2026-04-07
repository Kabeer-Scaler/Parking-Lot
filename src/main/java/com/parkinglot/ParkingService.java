package com.parkinglot;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface ParkingService {
    Ticket park(Vehicle vehicle, LocalDateTime entryTime, SlotType requestedSlotType, int entryGateNumber);
    BigDecimal exit(Ticket ticket, LocalDateTime exitTime);
    default BigDecimal exit(Ticket ticket) {
        return exit(ticket, LocalDateTime.now());
    }
    ParkingStatus status();
}
