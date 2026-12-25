package com.epam.bsp.dao;

import com.epam.bsp.dao.criteria.SearchCriteria;
import com.epam.bsp.entity.Furniture;
import java.util.List;

/**
 * Data access contract for querying furniture entities.
 */
public interface FurnitureDao<A extends Furniture> {
    List<A> find(SearchCriteria<A> criteria) throws DaoException;
}
