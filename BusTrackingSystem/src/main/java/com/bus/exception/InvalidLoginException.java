package com.bus.exception;

/**
 * Thrown when admin login fails
 * Replaces: System.out.println("Invalid login!")
 */
public class InvalidLoginException extends RuntimeException {
    public InvalidLoginException() {
        super("Invalid username or password!");
    }
}
