package com.epam.bsp.controller;

/**
 * Default immutable {@link Response} implementation.
 */
public final class ResponseImpl implements Response {
    private final String message;
    private final boolean ok;
    private final boolean out;

    private ResponseImpl(String message, boolean ok, boolean out) {
        this.message = message == null ? "" : message;
        this.ok = ok;
        this.out = out;
    }

    public static Response ok(String message) {
        return new ResponseImpl(message, true, false);
    }

    public static Response exit(String message) {
        return new ResponseImpl(message, true, true);
    }

    public static Response error(String message) {
        return new ResponseImpl(message, false, false);
    }

    public static Response fatalError(String message) {
        return new ResponseImpl(message, false, true);
    }

    @Override
    public String responseString() {
        return message;
    }

    @Override
    public boolean isOk() {
        return ok;
    }

    @Override
    public boolean isOut() {
        return out;
    }
}
