package com.epam.bsp;

import java.util.Objects;

/**
 * Pure-Java assertion helpers for running unit tests without external frameworks.
 */
public final class TestAssertions {
    private TestAssertions() {
    }

    public static void assertTrue(boolean condition, String message) {
        if (!condition) {
            throw new AssertionError(message);
        }
    }

    public static void assertFalse(boolean condition, String message) {
        if (condition) {
            throw new AssertionError(message);
        }
    }

    public static void assertEquals(Object expected, Object actual, String message) {
        if (!Objects.equals(expected, actual)) {
            throw new AssertionError(message + " (expected: " + expected + ", actual: " + actual + ")");
        }
    }

    public static void assertThrows(
            Class<? extends Throwable> expectedType, ThrowingRunnable action, String message) {
        try {
            action.run();
        } catch (Throwable t) {
            if (expectedType.isInstance(t)) {
                return;
            }
            throw new AssertionError(
                    message + " (expected " + expectedType.getName() + ", got " + t.getClass().getName() + ")", t);
        }
        throw new AssertionError(message + " (expected " + expectedType.getName() + ", nothing thrown)");
    }

    @FunctionalInterface
    public interface ThrowingRunnable {
        void run() throws Throwable;
    }
}
