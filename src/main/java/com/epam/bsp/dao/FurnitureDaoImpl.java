package com.epam.bsp.dao;

import com.epam.bsp.dao.criteria.SearchCriteria;
import com.epam.bsp.entity.Furniture;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Default {@link FurnitureDao} querying a {@link Source} with {@link SearchCriteria}.
 */
public class FurnitureDaoImpl<A extends Furniture> implements FurnitureDao<A> {
    private final Source<? extends A> source;

    public FurnitureDaoImpl(Source<? extends A> source) {
        if (source == null) {
            throw new IllegalArgumentException("Source must not be null");
        }
        this.source = source;
    }

    @Override
    public List<A> find(SearchCriteria<A> criteria) throws DaoException {
        if (criteria == null) {
            throw new IllegalArgumentException("SearchCriteria must not be null");
        }
        List<A> result = new ArrayList<>();
        try {
            source.init();
            while (source.hasNext()) {
                A item = source.next();
                if (criteria.matches(item)) {
                    result.add(item);
                }
            }
            return result;
        } finally {
            try {
                source.close();
            } catch (IOException e) {
                throw new DaoException("Failed to close source", e);
            }
        }
    }
}
