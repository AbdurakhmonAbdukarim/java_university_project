package com.epam.bsp.dao.csv;

import com.epam.bsp.dao.DaoException;
import com.epam.bsp.entity.Table;

/**
 * Semicolon-delimited CSV source for {@link Table} entities.
 */
public class TableCsvSourceImpl extends AbstractCsvSource<Table> {
    public TableCsvSourceImpl(String csvLocation) {
        super(csvLocation);
    }

    @Override
    public Class<Table> getEntityType() {
        return Table.class;
    }

    @Override
    protected Table parseRow(String[] columns) throws DaoException {
        if (columns.length != 10) {
            throw new DaoException("Expected 10 columns for Table CSV row, got " + columns.length);
        }
        return new Table(
                parseInt(columns[0], "id"),
                columns[1].trim(),
                parseDouble(columns[2], "price"),
                parseDouble(columns[3], "weightKg"),
                parseInt(columns[4], "quantity"),
                columns[5].trim(),
                parseInt(columns[6], "seatingCapacity"),
                parseDouble(columns[7], "lengthCm"),
                parseDouble(columns[8], "widthCm"),
                parseDouble(columns[9], "heightCm"));
    }
}
