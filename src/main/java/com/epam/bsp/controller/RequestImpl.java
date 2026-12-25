package com.epam.bsp.controller;

/**
 * Default immutable {@link Request} implementation.
 */
public final class RequestImpl implements Request {
    private final String rawRequest;

    public RequestImpl(String rawRequest) {
        this.rawRequest = rawRequest == null ? "" : rawRequest;
    }

    @Override
    public String requestString() {
        return rawRequest;
    }
}
