package com.epam.bsp.dao.criteria;

/**
 * Predicate parameter matching an entity of type {@code A}.
 */
@FunctionalInterface
public interface Parameter<A> {
    boolean matches(A item);

    static <A> Parameter<A> any() {
        return item -> true;
    }

    static <A> Parameter<A> none() {
        return item -> false;
    }
}
