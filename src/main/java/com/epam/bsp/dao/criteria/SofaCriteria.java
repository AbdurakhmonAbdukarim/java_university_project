package com.epam.bsp.dao.criteria;

import com.epam.bsp.entity.Sofa;

/**
 * Search criteria for {@link Sofa} entities.
 */
public class SofaCriteria extends AbstractCriteria<Sofa> {
    public SofaCriteria() {
        super(Sofa.class);
    }

    public void addUpholstery(String upholstery) {
        if (upholstery != null && !upholstery.trim().isEmpty()) {
            String target = upholstery.trim();
            addParameter(sofa -> sofa.getUpholstery().equalsIgnoreCase(target));
        }
    }

    public void addSeatsRange(Range<Integer> range) {
        if (range != null) {
            addParameter(sofa -> range.contains(sofa.getSeats()));
        }
    }

    public void addFoldable(boolean foldable) {
        addParameter(sofa -> sofa.isFoldable() == foldable);
    }
}
