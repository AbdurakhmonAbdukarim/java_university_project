package com.epam.bsp.controller;

/**
 * Front Controller contract decoupling the View from command execution.
 */
public interface Controller {
    Request createRequest(String rawInput);

    Response execute(Request request);
}
