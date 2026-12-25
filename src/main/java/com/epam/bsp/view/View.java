package com.epam.bsp.view;

/**
 * Presentation layer contract for running the UI loop and reporting fatal errors.
 */
public interface View {
    void start();

    void crash(String message);
}
