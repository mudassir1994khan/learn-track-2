package com.airtribe.learntrack.exception;

/**
 * Exception thrown when user input is invalid.
 */
public class InvalidInputException extends RuntimeException {

    public InvalidInputException(String message) {
        super(message);
    }

    public InvalidInputException(String fieldName, String reason) {
        super("Invalid " + fieldName + ": " + reason);
    }
}
