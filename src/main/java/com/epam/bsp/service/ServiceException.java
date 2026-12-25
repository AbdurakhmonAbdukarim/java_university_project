package com.epam.bsp.service;

/**
 * Checked exception representing business/service layer failures.
 */
public class ServiceException extends Exception {
    public ServiceException(String message) {
        super(message);
    }

    public ServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
