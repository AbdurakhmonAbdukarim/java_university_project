package com.epam.bsp.dao.criteria;

import com.epam.bsp.entity.Furniture;

/**
 * Search criteria contract targeting a furniture type {@code A}.
 */
public interface SearchCriteria<A extends Furniture> {
    Class<A> getTargetType();

    boolean matches(A item);
}
