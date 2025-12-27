package com.airtribe.learntrack.util;

/**
 * Utility class for generating unique IDs for entities.
 * Uses static counters to ensure uniqueness across the application.
 */
public final class IdGenerator {

    private static int studentIdCounter = 0;
    private static int courseIdCounter = 0;
    private static int enrollmentIdCounter = 0;

    private IdGenerator() {
        // Prevent instantiation
    }

    /**
     * Generates the next unique student ID.
     * @return the next student ID
     */
    public static int getNextStudentId() {
        return ++studentIdCounter;
    }

    /**
     * Generates the next unique course ID.
     * @return the next course ID
     */
    public static int getNextCourseId() {
        return ++courseIdCounter;
    }

    /**
     * Generates the next unique enrollment ID.
     * @return the next enrollment ID
     */
    public static int getNextEnrollmentId() {
        return ++enrollmentIdCounter;
    }

    /**
     * Gets the current student ID counter value.
     * @return current student ID counter
     */
    public static int getCurrentStudentId() {
        return studentIdCounter;
    }

    /**
     * Gets the current course ID counter value.
     * @return current course ID counter
     */
    public static int getCurrentCourseId() {
        return courseIdCounter;
    }

    /**
     * Gets the current enrollment ID counter value.
     * @return current enrollment ID counter
     */
    public static int getCurrentEnrollmentId() {
        return enrollmentIdCounter;
    }
}
