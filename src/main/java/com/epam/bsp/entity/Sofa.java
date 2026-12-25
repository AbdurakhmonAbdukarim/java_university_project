package com.epam.bsp.entity;

import java.util.Objects;

/**
 * Domain entity representing a sofa in the furniture warehouse.
 */
public class Sofa extends Furniture {
    private static final long serialVersionUID = 1L;

    private final String upholstery;
    private final int seats;
    private final boolean foldable;

    public Sofa(
            int id,
            String name,
            double price,
            double weightKg,
            int quantity,
            String upholstery,
            int seats,
            boolean foldable) {
        super(id, name, price, weightKg, quantity);
        if (upholstery == null || upholstery.trim().isEmpty()) {
            throw new IllegalArgumentException("Sofa upholstery must not be blank");
        }
        if (seats <= 0) {
            throw new IllegalArgumentException("Sofa seats must be positive");
        }
        this.upholstery = upholstery.trim();
        this.seats = seats;
        this.foldable = foldable;
    }

    @Override
    public String getCategory() {
        return "Sofa";
    }

    public String getUpholstery() {
        return upholstery;
    }

    public int getSeats() {
        return seats;
    }

    public boolean isFoldable() {
        return foldable;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        Sofa sofa = (Sofa) o;
        return seats == sofa.seats
                && foldable == sofa.foldable
                && Objects.equals(upholstery, sofa.upholstery);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), upholstery, seats, foldable);
    }

    @Override
    public String toString() {
        return String.format(
                "%s | Upholstery: %s | Seats: %d | Foldable: %s",
                super.toString(), upholstery, seats, foldable ? "Yes" : "No");
    }
}
