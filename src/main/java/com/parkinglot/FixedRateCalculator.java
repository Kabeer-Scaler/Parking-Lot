package com.parkinglot;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.Map;
import java.util.Objects;

public final class FixedRateCalculator implements RateCalculator {
    private final Map<SlotType, BigDecimal> hourlyRates;

    public FixedRateCalculator(Map<SlotType, BigDecimal> hourlyRates) {
        this.hourlyRates = Map.copyOf(Objects.requireNonNull(hourlyRates, "hourlyRates must not be null"));
    }

    @Override
    public BigDecimal calculate(SlotType slotType, Duration parkedDuration) {
        Objects.requireNonNull(slotType, "slotType must not be null");
        Objects.requireNonNull(parkedDuration, "parkedDuration must not be null");

        BigDecimal rate = hourlyRates.get(slotType);
        if (rate == null) {
            throw new IllegalArgumentException("No hourly rate configured for " + slotType);
        }

        long minutes = parkedDuration.toMinutes();
        long hours = minutes / 60;
        if (minutes % 60 != 0) {
            hours += 1;
        }
        if (hours <= 0) {
            hours = 1;
        }

        return rate.multiply(BigDecimal.valueOf(hours));
    }
}
