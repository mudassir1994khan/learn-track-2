package com.airtribe.learntrack.exception;

/**
 * Exception thrown when an entity (Student, Course, or Enrollment) is not found.
 */
public class EntityNotFoundException extends RuntimeException {

    public EntityNotFoundException(String message) {
        super(message);
    }

    public EntityNotFoundException(String entityType, int id) {
        super(entityType + " not found with ID: " + id);
    }
}
