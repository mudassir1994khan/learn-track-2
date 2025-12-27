package com.airtribe.learntrack.util;

import com.airtribe.learntrack.exception.InvalidInputException;

/**
 * Utility class for validating user input.
 */
public final class InputValidator {

    private static final String EMAIL_REGEX = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$";

    private InputValidator() {
        // Prevent instantiation
    }

    /**
     * Validates that a string is not null or empty.
     * @param value the string to validate
     * @param fieldName the name of the field (for error message)
     * @throws InvalidInputException if validation fails
     */
    public static void validateNotEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException(fieldName, "cannot be empty");
        }
    }

    /**
     * Validates that an email has a valid format.
     * @param email the email to validate
     * @throws InvalidInputException if validation fails
     */
    public static void validateEmail(String email) {
        if (email == null || !email.matches(EMAIL_REGEX)) {
            throw new InvalidInputException("email", "invalid format");
        }
    }

    /**
     * Validates that a number is positive.
     * @param value the number to validate
     * @param fieldName the name of the field (for error message)
     * @throws InvalidInputException if validation fails
     */
    public static void validatePositive(int value, String fieldName) {
        if (value <= 0) {
            throw new InvalidInputException(fieldName, "must be a positive number");
        }
    }

    /**
     * Validates that a number is non-negative.
     * @param value the number to validate
     * @param fieldName the name of the field (for error message)
     * @throws InvalidInputException if validation fails
     */
    public static void validateNonNegative(int value, String fieldName) {
        if (value < 0) {
            throw new InvalidInputException(fieldName, "cannot be negative");
        }
    }

    /**
     * Checks if a string is null or empty.
     * @param value the string to check
     * @return true if null or empty, false otherwise
     */
    public static boolean isEmpty(String value) {
        return value == null || value.trim().isEmpty();
    }

    /**
     * Checks if an email has a valid format.
     * @param email the email to check
     * @return true if valid, false otherwise
     */
    public static boolean isValidEmail(String email) {
        return email != null && email.matches(EMAIL_REGEX);
    }
}
