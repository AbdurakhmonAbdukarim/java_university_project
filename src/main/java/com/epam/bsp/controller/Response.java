package com.epam.bsp.controller;

/**
 * Response abstraction returned from Controller to View.
 */
public interface Response {
    String responseString();

    boolean isOk();

    boolean isOut();
}
