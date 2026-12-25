package com.epam.bsp.entity;

import java.io.Serializable;
import java.util.Objects;

/**
 * Abstract base domain entity representing a furniture item in the warehouse.
 */
public abstract class Furniture implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int id;
    private final String name;
    private final double price;
    private final double weightKg;
    private final int quantity;

    protected Furniture(int id, String name, double price, double weightKg, int quantity) {
        if (id <= 0) {
            throw new IllegalArgumentException("Furniture id must be positive");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Furniture name must not be blank");
        }
        if (price < 0) {
            throw new IllegalArgumentException("Furniture price must be non-negative");
        }
        if (weightKg <= 0) {
            throw new IllegalArgumentException("Furniture weight must be positive");
        }
        if (quantity < 0) {
            throw new IllegalArgumentException("Furniture quantity must be non-negative");
        }
        this.id = id;
        this.name = name.trim();
        this.price = price;
        this.weightKg = weightKg;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public int getQuantity() {
        return quantity;
    }

    /**
     * Returns the total inventory cost of this item ({@code price * quantity}).
     */
    public double getTotalCost() {
        return price * quantity;
    }

    /**
     * Returns the furniture category name (e.g., "Chair", "Table", "Sofa").
     */
    public abstract String getCategory();

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Furniture furniture = (Furniture) o;
        return id == furniture.id
                && Double.compare(furniture.price, price) == 0
                && Double.compare(furniture.weightKg, weightKg) == 0
                && quantity == furniture.quantity
                && Objects.equals(name, furniture.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, price, weightKg, quantity);
    }

    @Override
    public String toString() {
        return String.format(
                "[%s #%d] %s | Price: $%.2f | Qty: %d | Total: $%.2f | Weight: %.1f kg",
                getCategory(), id, name, price, quantity, getTotalCost(), weightKg);
    }
}
