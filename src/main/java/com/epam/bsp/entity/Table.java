package com.epam.bsp.entity;

import java.util.Objects;

/**
 * Domain entity representing a table in the furniture warehouse.
 */
public class Table extends Furniture {
    private static final long serialVersionUID = 1L;

    private final String shape;
    private final int seatingCapacity;
    private final double lengthCm;
    private final double widthCm;
    private final double heightCm;

    public Table(
            int id,
            String name,
            double price,
            double weightKg,
            int quantity,
            String shape,
            int seatingCapacity,
            double lengthCm,
            double widthCm,
            double heightCm) {
        super(id, name, price, weightKg, quantity);
        if (shape == null || shape.trim().isEmpty()) {
            throw new IllegalArgumentException("Table shape must not be blank");
        }
        if (seatingCapacity <= 0 || lengthCm <= 0 || widthCm <= 0 || heightCm <= 0) {
            throw new IllegalArgumentException("Table dimensions and seating capacity must be positive");
        }
        this.shape = shape.trim();
        this.seatingCapacity = seatingCapacity;
        this.lengthCm = lengthCm;
        this.widthCm = widthCm;
        this.heightCm = heightCm;
    }

    @Override
    public String getCategory() {
        return "Table";
    }

    public String getShape() {
        return shape;
    }

    public int getSeatingCapacity() {
        return seatingCapacity;
    }

    public double getLengthCm() {
        return lengthCm;
    }

    public double getWidthCm() {
        return widthCm;
    }

    public double getHeightCm() {
        return heightCm;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        Table table = (Table) o;
        return seatingCapacity == table.seatingCapacity
                && Double.compare(table.lengthCm, lengthCm) == 0
                && Double.compare(table.widthCm, widthCm) == 0
                && Double.compare(table.heightCm, heightCm) == 0
                && Objects.equals(shape, table.shape);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), shape, seatingCapacity, lengthCm, widthCm, heightCm);
    }

    @Override
    public String toString() {
        return String.format(
                "%s | Shape: %s | Seats: %d | Size: %.0fx%.0fx%.0f cm",
                super.toString(), shape, seatingCapacity, lengthCm, widthCm, heightCm);
    }
}
