package com.bus.exception;

/**
 * Thrown when trying to add a bus with a duplicate number
 */
public class DuplicateBusException extends RuntimeException {
    public DuplicateBusException(String number) {
        super("Bus with number '" + number + "' already exists!");
    }
}
