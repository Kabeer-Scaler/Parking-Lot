package com.parkinglot;

import java.math.BigDecimal;
import java.time.Duration;

public interface RateCalculator {
    BigDecimal calculate(SlotType slotType, Duration parkedDuration);
}
