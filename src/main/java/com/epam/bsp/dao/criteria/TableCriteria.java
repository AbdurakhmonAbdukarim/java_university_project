package com.epam.bsp.dao.criteria;

import com.epam.bsp.entity.Table;

/**
 * Search criteria for {@link Table} entities.
 */
public class TableCriteria extends AbstractCriteria<Table> {
    public TableCriteria() {
        super(Table.class);
    }

    public void addShape(String shape) {
        if (shape != null && !shape.trim().isEmpty()) {
            String target = shape.trim();
            addParameter(table -> table.getShape().equalsIgnoreCase(target));
        }
    }

    public void addSeatingCapacityRange(Range<Integer> range) {
        if (range != null) {
            addParameter(table -> range.contains(table.getSeatingCapacity()));
        }
    }
}
