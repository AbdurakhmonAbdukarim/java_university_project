package com.epam.bsp.service;

import com.epam.bsp.dao.criteria.SearchCriteria;
import com.epam.bsp.entity.Furniture;
import java.util.List;

/**
 * Business logic contract for querying and aggregating furniture warehouse inventory.
 */
public interface FurnitureService {
    <A extends Furniture> List<A> find(SearchCriteria<A> criteria) throws ServiceException;

    List<Furniture> listAllSorted(String sortBy, boolean ascending) throws ServiceException;

    double calculateTotalInventoryCost() throws ServiceException;
}
