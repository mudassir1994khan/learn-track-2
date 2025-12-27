package com.airtribe.learntrack.constants;

/**
 * Application-wide constants for LearnTrack.
 */
public final class AppConstants {

    private AppConstants() {
        // Prevent instantiation
    }

    // Application Info
    public static final String APP_NAME = "LearnTrack";
    public static final String APP_VERSION = "1.0.0";

    // Menu Headers
    public static final String MAIN_MENU_HEADER = "=== LearnTrack Main Menu ===";
    public static final String STUDENT_MENU_HEADER = "--- Student Management ---";
    public static final String COURSE_MENU_HEADER = "--- Course Management ---";
    public static final String ENROLLMENT_MENU_HEADER = "--- Enrollment Management ---";

    // Messages
    public static final String INVALID_OPTION = "Invalid option. Please try again.";
    public static final String STUDENT_NOT_FOUND = "Student not found with the given ID.";
    public static final String COURSE_NOT_FOUND = "Course not found with the given ID.";
    public static final String ENROLLMENT_NOT_FOUND = "Enrollment not found with the given ID.";
    public static final String NO_STUDENTS = "No students found.";
    public static final String NO_COURSES = "No courses found.";
    public static final String NO_ENROLLMENTS = "No enrollments found.";
    public static final String OPERATION_SUCCESS = "Operation completed successfully.";
    public static final String OPERATION_CANCELLED = "Operation cancelled.";

    // Prompts
    public static final String ENTER_CHOICE = "Enter your choice: ";
    public static final String PRESS_ENTER = "Press Enter to continue...";
}
