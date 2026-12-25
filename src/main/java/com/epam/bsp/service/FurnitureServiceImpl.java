package com.epam.bsp.service;

import com.epam.bsp.dao.DaoException;
import com.epam.bsp.dao.DaoFactory;
import com.epam.bsp.dao.FurnitureDao;
import com.epam.bsp.dao.criteria.FurnitureCriteria;
import com.epam.bsp.dao.criteria.SearchCriteria;
import com.epam.bsp.entity.Furniture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Default {@link FurnitureService} delegating persistence queries to {@link DaoFactory}.
 */
public class FurnitureServiceImpl implements FurnitureService {
    private static final Map<String, Comparator<Furniture>> SORT_COMPARATORS = createComparators();

    private final DaoFactory daoFactory;

    public FurnitureServiceImpl() {
        this(DaoFactory.getInstance());
    }

    public FurnitureServiceImpl(DaoFactory daoFactory) {
        if (daoFactory == null) {
            throw new IllegalArgumentException("DaoFactory must not be null");
        }
        this.daoFactory = daoFactory;
    }

    @Override
    @SuppressWarnings("unchecked")
    public <A extends Furniture> List<A> find(SearchCriteria<A> criteria) throws ServiceException {
        if (criteria == null) {
            throw new ServiceException("SearchCriteria must not be null");
        }
        try {
            if (Furniture.class.equals(criteria.getTargetType())) {
                List<Furniture> combined = new ArrayList<>();
                for (FurnitureDao<? extends Furniture> dao : daoFactory.getAllDaos()) {
                    combined.addAll(findInDao((FurnitureDao<Furniture>) dao, (SearchCriteria<Furniture>) criteria));
                }
                return (List<A>) combined;
            }
            FurnitureDao<A> dao = daoFactory.getDao(criteria.getTargetType());
            return dao.find(criteria);
        } catch (DaoException | RuntimeException e) {
            throw new ServiceException("Failed to search furniture: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Furniture> listAllSorted(String sortBy, boolean ascending) throws ServiceException {
        String key = (sortBy == null || sortBy.trim().isEmpty()) ? "id" : sortBy.trim().toLowerCase();
        Comparator<Furniture> comparator = SORT_COMPARATORS.get(key);
        if (comparator == null) {
            throw new ServiceException(
                    "Unsupported sort field: " + sortBy + ". Allowed: " + SORT_COMPARATORS.keySet());
        }
        List<Furniture> all = find(new FurnitureCriteria());
        all.sort(ascending ? comparator : comparator.reversed());
        return all;
    }

    @Override
    public double calculateTotalInventoryCost() throws ServiceException {
        double total = 0.0;
        for (Furniture item : find(new FurnitureCriteria())) {
            total += item.getTotalCost();
        }
        return total;
    }

    private static List<Furniture> findInDao(FurnitureDao<Furniture> dao, SearchCriteria<Furniture> criteria)
            throws DaoException {
        return dao.find(criteria);
    }

    private static Map<String, Comparator<Furniture>> createComparators() {
        Map<String, Comparator<Furniture>> map = new LinkedHashMap<>();
        map.put("id", Comparator.comparingInt(Furniture::getId));
        map.put("name", Comparator.comparing(Furniture::getName, String.CASE_INSENSITIVE_ORDER));
        map.put("category", Comparator.comparing(Furniture::getCategory, String.CASE_INSENSITIVE_ORDER));
        map.put("price", Comparator.comparingDouble(Furniture::getPrice));
        map.put("weight", Comparator.comparingDouble(Furniture::getWeightKg));
        map.put("quantity", Comparator.comparingInt(Furniture::getQuantity));
        map.put("totalcost", Comparator.comparingDouble(Furniture::getTotalCost));
        return Collections.unmodifiableMap(map);
    }
}
