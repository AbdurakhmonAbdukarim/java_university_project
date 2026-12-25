package com.epam.bsp.dao;

import com.epam.bsp.entity.Furniture;
import java.io.Closeable;

/**
 * Streaming source abstraction for reading furniture entities of type {@code A}.
 */
public interface Source<A extends Furniture> extends Closeable {
    Class<A> getEntityType();

    void init() throws DaoException;

    boolean hasNext() throws DaoException;

    A next() throws DaoException;
}
