package com.epam.bsp.dao.criteria;

import com.epam.bsp.entity.Furniture;
import java.util.ArrayList;
import java.util.List;

/**
 * Base {@link SearchCriteria} combining a list of {@link Parameter} predicates.
 */
public abstract class AbstractCriteria<A extends Furniture> implements SearchCriteria<A> {
    private final Class<A> targetType;
    private final List<Parameter<A>> parameters = new ArrayList<>();

    protected AbstractCriteria(Class<A> targetType) {
        if (targetType == null) {
            throw new IllegalArgumentException("Target type must not be null");
        }
        this.targetType = targetType;
    }

    protected void addParameter(Parameter<A> parameter) {
        if (parameter != null) {
            parameters.add(parameter);
        }
    }

    public void addId(int id) {
        addParameter(item -> item.getId() == id);
    }

    public void addNameContains(String text) {
        if (text != null && !text.trim().isEmpty()) {
            String needle = text.trim().toLowerCase();
            addParameter(item -> item.getName().toLowerCase().contains(needle));
        }
    }

    public void addPriceRange(Range<Double> range) {
        if (range != null) {
            addParameter(item -> range.contains(item.getPrice()));
        }
    }

    public void addWeightRange(Range<Double> range) {
        if (range != null) {
            addParameter(item -> range.contains(item.getWeightKg()));
        }
    }

    public void addQuantityRange(Range<Integer> range) {
        if (range != null) {
            addParameter(item -> range.contains(item.getQuantity()));
        }
    }

    @Override
    public Class<A> getTargetType() {
        return targetType;
    }

    @Override
    public boolean matches(A item) {
        if (item == null || !targetType.isInstance(item)) {
            return false;
        }
        for (Parameter<A> parameter : parameters) {
            if (!parameter.matches(item)) {
                return false;
            }
        }
        return true;
    }
}
