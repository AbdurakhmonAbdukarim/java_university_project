package com.epam.bsp.dao;

import com.epam.bsp.entity.Furniture;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Single-initialization registry factory for {@link FurnitureDao} instances.
 */
public final class DaoFactory {
    private static final DaoFactory INSTANCE = new DaoFactory();
    private Map<Class<? extends Furniture>, FurnitureDao<? extends Furniture>> registry;

    private DaoFactory() {
    }

    public static DaoFactory getInstance() {
        return INSTANCE;
    }

    public synchronized void init(Map<Class<? extends Furniture>, FurnitureDao<? extends Furniture>> daos) {
        if (this.registry != null) {
            throw new IllegalStateException("DaoFactory has already been initialized");
        }
        if (daos == null || daos.isEmpty()) {
            throw new IllegalArgumentException("DAO map must not be null or empty");
        }
        this.registry = Collections.unmodifiableMap(new LinkedHashMap<>(daos));
    }

    @SuppressWarnings("unchecked")
    public <A extends Furniture> FurnitureDao<A> getDao(Class<A> entityType) {
        if (registry == null) {
            throw new IllegalStateException("DaoFactory has not been initialized");
        }
        FurnitureDao<? extends Furniture> dao = registry.get(entityType);
        if (dao == null) {
            throw new IllegalArgumentException("No DAO registered for type: " + entityType.getName());
        }
        return (FurnitureDao<A>) dao;
    }

    public Collection<FurnitureDao<? extends Furniture>> getAllDaos() {
        if (registry == null) {
            throw new IllegalStateException("DaoFactory has not been initialized");
        }
        return registry.values();
    }
}
