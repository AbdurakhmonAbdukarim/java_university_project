package com.epam.bsp.dao.csv;

import com.epam.bsp.dao.DaoException;
import com.epam.bsp.entity.Chair;

/**
 * Semicolon-delimited CSV source for {@link Chair} entities.
 */
public class ChairCsvSourceImpl extends AbstractCsvSource<Chair> {
    public ChairCsvSourceImpl(String csvLocation) {
        super(csvLocation);
    }

    @Override
    public Class<Chair> getEntityType() {
        return Chair.class;
    }

    @Override
    protected Chair parseRow(String[] columns) throws DaoException {
        if (columns.length != 8) {
            throw new DaoException("Expected 8 columns for Chair CSV row, got " + columns.length);
        }
        return new Chair(
                parseInt(columns[0], "id"),
                columns[1].trim(),
                parseDouble(columns[2], "price"),
                parseDouble(columns[3], "weightKg"),
                parseInt(columns[4], "quantity"),
                columns[5].trim(),
                parseBoolean(columns[6], "hasArmrests"),
                parseInt(columns[7], "maxLoadKg"));
    }
}
