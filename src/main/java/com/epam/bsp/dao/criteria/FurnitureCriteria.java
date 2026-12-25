package com.epam.bsp.dao.criteria;

import com.epam.bsp.entity.Furniture;

/**
 * Generic criteria matching any {@link Furniture} subclass on common attributes.
 */
public class FurnitureCriteria extends AbstractCriteria<Furniture> {
    public FurnitureCriteria() {
        super(Furniture.class);
    }
}
