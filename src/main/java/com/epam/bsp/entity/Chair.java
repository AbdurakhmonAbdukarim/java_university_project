package com.epam.bsp.entity;

import java.util.Objects;

/**
 * Domain entity representing a chair in the furniture warehouse.
 */
public class Chair extends Furniture {
    private static final long serialVersionUID = 1L;

    private final String material;
    private final boolean hasArmrests;
    private final int maxLoadKg;

    public Chair(
            int id,
            String name,
            double price,
            double weightKg,
            int quantity,
            String material,
            boolean hasArmrests,
            int maxLoadKg) {
        super(id, name, price, weightKg, quantity);
        if (material == null || material.trim().isEmpty()) {
            throw new IllegalArgumentException("Chair material must not be blank");
        }
        if (maxLoadKg <= 0) {
            throw new IllegalArgumentException("Chair maxLoadKg must be positive");
        }
        this.material = material.trim();
        this.hasArmrests = hasArmrests;
        this.maxLoadKg = maxLoadKg;
    }

    @Override
    public String getCategory() {
        return "Chair";
    }

    public String getMaterial() {
        return material;
    }

    public boolean isHasArmrests() {
        return hasArmrests;
    }

    public int getMaxLoadKg() {
        return maxLoadKg;
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) {
            return false;
        }
        Chair chair = (Chair) o;
        return hasArmrests == chair.hasArmrests
                && maxLoadKg == chair.maxLoadKg
                && Objects.equals(material, chair.material);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), material, hasArmrests, maxLoadKg);
    }

    @Override
    public String toString() {
        return String.format(
                "%s | Material: %s | Armrests: %s | Max Load: %d kg",
                super.toString(), material, hasArmrests ? "Yes" : "No", maxLoadKg);
    }
}
