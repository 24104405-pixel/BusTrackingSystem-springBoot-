package com.bus.exception;

/**
 * Thrown when a bus with the given ID is not found
 * Replaces: System.out.println("Bus not found!")
 */
public class BusNotFoundException extends RuntimeException {
    public BusNotFoundException(Long id) {
        super("Bus not found with ID: " + id);
    }
    public BusNotFoundException(String message) {
        super(message);
    }
}
