package com.epam.bsp.dao.csv;

import com.epam.bsp.dao.DaoException;
import com.epam.bsp.entity.Sofa;

/**
 * Semicolon-delimited CSV source for {@link Sofa} entities.
 */
public class SofaCsvSourceImpl extends AbstractCsvSource<Sofa> {
    public SofaCsvSourceImpl(String csvLocation) {
        super(csvLocation);
    }

    @Override
    public Class<Sofa> getEntityType() {
        return Sofa.class;
    }

    @Override
    protected Sofa parseRow(String[] columns) throws DaoException {
        if (columns.length != 8) {
            throw new DaoException("Expected 8 columns for Sofa CSV row, got " + columns.length);
        }
        return new Sofa(
                parseInt(columns[0], "id"),
                columns[1].trim(),
                parseDouble(columns[2], "price"),
                parseDouble(columns[3], "weightKg"),
                parseInt(columns[4], "quantity"),
                columns[5].trim(),
                parseInt(columns[6], "seats"),
                parseBoolean(columns[7], "foldable"));
    }
}
