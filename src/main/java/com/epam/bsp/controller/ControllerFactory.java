package com.epam.bsp.controller;

/**
 * Single-initialization singleton factory for {@link Controller}.
 */
public final class ControllerFactory {
    private static final ControllerFactory INSTANCE = new ControllerFactory();
    private Controller controller;

    private ControllerFactory() {
    }

    public static ControllerFactory getInstance() {
        return INSTANCE;
    }

    public synchronized void init(Controller controller) {
        if (this.controller != null) {
            throw new IllegalStateException("ControllerFactory has already been initialized");
        }
        if (controller == null) {
            throw new IllegalArgumentException("Controller must not be null");
        }
        this.controller = controller;
    }

    public Controller getController() {
        if (controller == null) {
            throw new IllegalStateException("ControllerFactory has not been initialized");
        }
        return controller;
    }
}
