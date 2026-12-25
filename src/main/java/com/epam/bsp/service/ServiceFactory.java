package com.epam.bsp.service;

/**
 * Single-initialization singleton factory for {@link FurnitureService}.
 */
public final class ServiceFactory {
    private static final ServiceFactory INSTANCE = new ServiceFactory();
    private FurnitureService furnitureService;

    private ServiceFactory() {
    }

    public static ServiceFactory getInstance() {
        return INSTANCE;
    }

    public synchronized void init(FurnitureService furnitureService) {
        if (this.furnitureService != null) {
            throw new IllegalStateException("ServiceFactory has already been initialized");
        }
        if (furnitureService == null) {
            throw new IllegalArgumentException("FurnitureService must not be null");
        }
        this.furnitureService = furnitureService;
    }

    public FurnitureService getFurnitureService() {
        if (furnitureService == null) {
            throw new IllegalStateException("ServiceFactory has not been initialized");
        }
        return furnitureService;
    }
}
