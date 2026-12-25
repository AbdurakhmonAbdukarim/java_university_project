package com.epam.bsp.dao.criteria;

import com.epam.bsp.entity.Chair;

/**
 * Search criteria for {@link Chair} entities.
 */
public class ChairCriteria extends AbstractCriteria<Chair> {
    public ChairCriteria() {
        super(Chair.class);
    }

    public void addMaterial(String material) {
        if (material != null && !material.trim().isEmpty()) {
            String target = material.trim();
            addParameter(chair -> chair.getMaterial().equalsIgnoreCase(target));
        }
    }

    public void addHasArmrests(boolean hasArmrests) {
        addParameter(chair -> chair.isHasArmrests() == hasArmrests);
    }

    public void addMaxLoadRange(Range<Integer> range) {
        if (range != null) {
            addParameter(chair -> range.contains(chair.getMaxLoadKg()));
        }
    }
}
