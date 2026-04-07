package com.parkinglot;

import java.util.Objects;

public final class EntryGate {
    private final int gateNumber;
    private final String name;

    public EntryGate(int gateNumber, String name) {
        this.gateNumber = gateNumber;
        this.name = Objects.requireNonNull(name, "name must not be null");
    }

    public int getGateNumber() {
        return gateNumber;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "EntryGate{" + "gateNumber=" + gateNumber + ", name='" + name + '\'' + '}';
    }
}
