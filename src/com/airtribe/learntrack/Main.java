package com.airtribe.learntrack;

import com.airtribe.learntrack.constants.AppConstants;
import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.service.CourseService;
import com.airtribe.learntrack.service.EnrollmentService;
import com.airtribe.learntrack.service.StudentService;
import java.util.List;
import java.util.Scanner;

/**
 * Main class for the LearnTrack application.
 * Provides a menu-driven console interface for managing students, courses, and enrollments.
 */
public class Main {

    private static Scanner scanner;
    private static StudentService studentService;
    private static CourseService courseService;
    private static EnrollmentService enrollmentService;

    public static void main(String[] args) {
        initializeApplication();
        runMainMenu();
        scanner.close();
        System.out.println("Thank you for using LearnTrack. Goodbye!");
    }

    private static void initializeApplication() {
        scanner = new Scanner(System.in);

        // Initialize repositories
        StudentRepository studentRepository = new StudentRepository();
        CourseRepository courseRepository = new CourseRepository();
        EnrollmentRepository enrollmentRepository = new EnrollmentRepository();

        // Initialize services
        studentService = new StudentService(studentRepository);
        courseService = new CourseService(courseRepository);
        enrollmentService = new EnrollmentService(enrollmentRepository, studentService, courseService);

        System.out.println("Welcome to " + AppConstants.APP_NAME + " v" + AppConstants.APP_VERSION);
        System.out.println("================================================");
    }

    private static void runMainMenu() {
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println(AppConstants.MAIN_MENU_HEADER);
            System.out.println("1. Student Management");
            System.out.println("2. Course Management");
            System.out.println("3. Enrollment Management");
            System.out.println("4. Exit");
            System.out.println();

            int choice = readIntInput(AppConstants.ENTER_CHOICE);

            switch (choice) {
                case 1:
                    runStudentMenu();
                    break;
                case 2:
                    runCourseMenu();
                    break;
                case 3:
                    runEnrollmentMenu();
                    break;
                case 4:
                    running = false;
                    break;
                default:
                    System.out.println(AppConstants.INVALID_OPTION);
            }
        }
    }

    // ==================== Student Management ====================

    private static void runStudentMenu() {
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println(AppConstants.STUDENT_MENU_HEADER);
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Search Student by ID");
            System.out.println("4. Update Student");
            System.out.println("5. Deactivate Student");
            System.out.println("6. Back to Main Menu");
            System.out.println();

            int choice = readIntInput(AppConstants.ENTER_CHOICE);

            switch (choice) {
                case 1:
                    addStudent();
                    break;
                case 2:
                    viewAllStudents();
                    break;
                case 3:
                    searchStudentById();
                    break;
                case 4:
                    updateStudent();
                    break;
                case 5:
                    deactivateStudent();
                    break;
                case 6:
                    running = false;
                    break;
                default:
                    System.out.println(AppConstants.INVALID_OPTION);
            }
        }
    }

    private static void addStudent() {
        System.out.println("\n--- Add New Student ---");

        try {
            System.out.print("Enter first name: ");
            String firstName = scanner.nextLine().trim();

            System.out.print("Enter last name: ");
            String lastName = scanner.nextLine().trim();

            System.out.print("Enter email (or press Enter to skip): ");
            String email = scanner.nextLine().trim();

            System.out.print("Enter batch: ");
            String batch = scanner.nextLine().trim();

            Student student;
            if (email.isEmpty()) {
                student = studentService.addStudent(firstName, lastName, batch);
            } else {
                student = studentService.addStudent(firstName, lastName, email, batch);
            }

            System.out.println("\nStudent added successfully!");
            System.out.println("Student ID: " + student.getId());
            System.out.println(student);

        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAllStudents() {
        System.out.println("\n--- All Students ---");
        List<Student> students = studentService.getAllStudents();

        if (students.isEmpty()) {
            System.out.println(AppConstants.NO_STUDENTS);
            return;
        }

        System.out.println("Total students: " + students.size());
        System.out.println();
        for (Student student : students) {
            printStudentDetails(student);
            System.out.println();
        }
    }

    private static void searchStudentById() {
        System.out.println("\n--- Search Student ---");

        try {
            int id = readIntInput("Enter student ID: ");
            Student student = studentService.findById(id);
            System.out.println("\nStudent found:");
            printStudentDetails(student);

        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateStudent() {
        System.out.println("\n--- Update Student ---");

        try {
            int id = readIntInput("Enter student ID: ");
            Student student = studentService.findById(id);
            System.out.println("Current details: " + student);
            System.out.println("(Press Enter to keep current value)");

            System.out.print("Enter new first name [" + student.getFirstName() + "]: ");
            String firstName = scanner.nextLine().trim();
            if (firstName.isEmpty()) firstName = student.getFirstName();

            System.out.print("Enter new last name [" + student.getLastName() + "]: ");
            String lastName = scanner.nextLine().trim();
            if (lastName.isEmpty()) lastName = student.getLastName();

            System.out.print("Enter new email [" + student.getEmail() + "]: ");
            String email = scanner.nextLine().trim();
            if (email.isEmpty()) email = student.getEmail();

            System.out.print("Enter new batch [" + student.getBatch() + "]: ");
            String batch = scanner.nextLine().trim();
            if (batch.isEmpty()) batch = student.getBatch();

            Student updated = studentService.updateStudent(id, firstName, lastName, email, batch);
            System.out.println("\nStudent updated successfully!");
            System.out.println(updated);

        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deactivateStudent() {
        System.out.println("\n--- Deactivate Student ---");

        try {
            int id = readIntInput("Enter student ID: ");
            Student student = studentService.findById(id);

            if (!student.isActive()) {
                System.out.println("Student is already inactive.");
                return;
            }

            System.out.println("Student to deactivate: " + student.getDisplayName());
            System.out.print("Are you sure? (y/n): ");
            String confirm = scanner.nextLine().trim().toLowerCase();

            if (confirm.equals("y") || confirm.equals("yes")) {
                studentService.deactivateStudent(id);
                System.out.println("Student deactivated successfully.");
            } else {
                System.out.println(AppConstants.OPERATION_CANCELLED);
            }

        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void printStudentDetails(Student student) {
        System.out.println("ID: " + student.getId());
        System.out.println("Name: " + student.getDisplayName());
        System.out.println("Email: " + (student.getEmail() != null ? student.getEmail() : "N/A"));
        System.out.println("Batch: " + student.getBatch());
        System.out.println("Status: " + (student.isActive() ? "Active" : "Inactive"));
    }

    // ==================== Course Management ====================

    private static void runCourseMenu() {
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println(AppConstants.COURSE_MENU_HEADER);
            System.out.println("1. Add Course");
            System.out.println("2. View All Courses");
            System.out.println("3. Search Course by ID");
            System.out.println("4. Update Course");
            System.out.println("5. Activate/Deactivate Course");
            System.out.println("6. Back to Main Menu");
            System.out.println();

            int choice = readIntInput(AppConstants.ENTER_CHOICE);

            switch (choice) {
                case 1:
                    addCourse();
                    break;
                case 2:
                    viewAllCourses();
                    break;
                case 3:
                    searchCourseById();
                    break;
                case 4:
                    updateCourse();
                    break;
                case 5:
                    toggleCourseStatus();
                    break;
                case 6:
                    running = false;
                    break;
                default:
                    System.out.println(AppConstants.INVALID_OPTION);
            }
        }
    }

    private static void addCourse() {
        System.out.println("\n--- Add New Course ---");

        try {
            System.out.print("Enter course name: ");
            String courseName = scanner.nextLine().trim();

            System.out.print("Enter description: ");
            String description = scanner.nextLine().trim();

            int duration = readIntInput("Enter duration (weeks): ");

            Course course = courseService.addCourse(courseName, description, duration);
            System.out.println("\nCourse added successfully!");
            System.out.println("Course ID: " + course.getId());
            System.out.println(course);

        } catch (InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAllCourses() {
        System.out.println("\n--- All Courses ---");
        List<Course> courses = courseService.getAllCourses();

        if (courses.isEmpty()) {
            System.out.println(AppConstants.NO_COURSES);
            return;
        }

        System.out.println("Total courses: " + courses.size());
        System.out.println();
        for (Course course : courses) {
            printCourseDetails(course);
            System.out.println();
        }
    }

    private static void searchCourseById() {
        System.out.println("\n--- Search Course ---");

        try {
            int id = readIntInput("Enter course ID: ");
            Course course = courseService.findById(id);
            System.out.println("\nCourse found:");
            printCourseDetails(course);

        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateCourse() {
        System.out.println("\n--- Update Course ---");

        try {
            int id = readIntInput("Enter course ID: ");
            Course course = courseService.findById(id);
            System.out.println("Current details: " + course);
            System.out.println("(Press Enter to keep current value, enter 0 for duration to keep current)");

            System.out.print("Enter new course name [" + course.getCourseName() + "]: ");
            String courseName = scanner.nextLine().trim();
            if (courseName.isEmpty()) courseName = course.getCourseName();

            System.out.print("Enter new description [" + course.getDescription() + "]: ");
            String description = scanner.nextLine().trim();
            if (description.isEmpty()) description = course.getDescription();

            int duration = readIntInput("Enter new duration [" + course.getDurationInWeeks() + "]: ");
            if (duration == 0) duration = course.getDurationInWeeks();

            Course updated = courseService.updateCourse(id, courseName, description, duration);
            System.out.println("\nCourse updated successfully!");
            System.out.println(updated);

        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void toggleCourseStatus() {
        System.out.println("\n--- Activate/Deactivate Course ---");

        try {
            int id = readIntInput("Enter course ID: ");
            Course course = courseService.findById(id);

            String currentStatus = course.isActive() ? "Active" : "Inactive";
            String newStatus = course.isActive() ? "Inactive" : "Active";

            System.out.println("Course: " + course.getCourseName());
            System.out.println("Current status: " + currentStatus);
            System.out.print("Change to " + newStatus + "? (y/n): ");
            String confirm = scanner.nextLine().trim().toLowerCase();

            if (confirm.equals("y") || confirm.equals("yes")) {
                courseService.toggleCourseStatus(id);
                System.out.println("Course status updated to: " + newStatus);
            } else {
                System.out.println(AppConstants.OPERATION_CANCELLED);
            }

        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void printCourseDetails(Course course) {
        System.out.println("ID: " + course.getId());
        System.out.println("Name: " + course.getCourseName());
        System.out.println("Description: " + course.getDescription());
        System.out.println("Duration: " + course.getDurationInWeeks() + " weeks");
        System.out.println("Status: " + (course.isActive() ? "Active" : "Inactive"));
    }

    // ==================== Enrollment Management ====================

    private static void runEnrollmentMenu() {
        boolean running = true;

        while (running) {
            System.out.println();
            System.out.println(AppConstants.ENROLLMENT_MENU_HEADER);
            System.out.println("1. Enroll Student in Course");
            System.out.println("2. View Enrollments by Student");
            System.out.println("3. View All Enrollments");
            System.out.println("4. Update Enrollment Status");
            System.out.println("5. Back to Main Menu");
            System.out.println();

            int choice = readIntInput(AppConstants.ENTER_CHOICE);

            switch (choice) {
                case 1:
                    enrollStudent();
                    break;
                case 2:
                    viewEnrollmentsByStudent();
                    break;
                case 3:
                    viewAllEnrollments();
                    break;
                case 4:
                    updateEnrollmentStatus();
                    break;
                case 5:
                    running = false;
                    break;
                default:
                    System.out.println(AppConstants.INVALID_OPTION);
            }
        }
    }

    private static void enrollStudent() {
        System.out.println("\n--- Enroll Student in Course ---");

        try {
            // Show active students
            List<Student> students = studentService.getActiveStudents();
            if (students.isEmpty()) {
                System.out.println("No active students available. Please add a student first.");
                return;
            }
            System.out.println("Active Students:");
            for (Student s : students) {
                System.out.println("  ID: " + s.getId() + " - " + s.getDisplayName());
            }

            int studentId = readIntInput("\nEnter student ID: ");

            // Show active courses
            List<Course> courses = courseService.getActiveCourses();
            if (courses.isEmpty()) {
                System.out.println("No active courses available. Please add a course first.");
                return;
            }
            System.out.println("\nActive Courses:");
            for (Course c : courses) {
                System.out.println("  ID: " + c.getId() + " - " + c.getDisplayInfo());
            }

            int courseId = readIntInput("\nEnter course ID: ");

            Enrollment enrollment = enrollmentService.enrollStudent(studentId, courseId);
            System.out.println("\nEnrollment successful!");
            System.out.println("Enrollment ID: " + enrollment.getId());
            printEnrollmentDetails(enrollment);

        } catch (EntityNotFoundException | InvalidInputException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewEnrollmentsByStudent() {
        System.out.println("\n--- View Enrollments by Student ---");

        try {
            int studentId = readIntInput("Enter student ID: ");
            Student student = studentService.findById(studentId);
            System.out.println("\nEnrollments for: " + student.getDisplayName());

            List<Enrollment> enrollments = enrollmentService.getEnrollmentsByStudent(studentId);

            if (enrollments.isEmpty()) {
                System.out.println("No enrollments found for this student.");
                return;
            }

            for (Enrollment enrollment : enrollments) {
                printEnrollmentDetails(enrollment);
                System.out.println();
            }

        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAllEnrollments() {
        System.out.println("\n--- All Enrollments ---");
        List<Enrollment> enrollments = enrollmentService.getAllEnrollments();

        if (enrollments.isEmpty()) {
            System.out.println(AppConstants.NO_ENROLLMENTS);
            return;
        }

        System.out.println("Total enrollments: " + enrollments.size());
        System.out.println();
        for (Enrollment enrollment : enrollments) {
            printEnrollmentDetails(enrollment);
            System.out.println();
        }
    }

    private static void updateEnrollmentStatus() {
        System.out.println("\n--- Update Enrollment Status ---");

        try {
            int enrollmentId = readIntInput("Enter enrollment ID: ");
            Enrollment enrollment = enrollmentService.findById(enrollmentId);

            System.out.println("Current enrollment details:");
            printEnrollmentDetails(enrollment);

            System.out.println("\nSelect new status:");
            System.out.println("1. Active");
            System.out.println("2. Completed");
            System.out.println("3. Cancelled");

            int choice = readIntInput("Enter choice: ");

            EnrollmentStatus newStatus;
            switch (choice) {
                case 1:
                    newStatus = EnrollmentStatus.ACTIVE;
                    break;
                case 2:
                    newStatus = EnrollmentStatus.COMPLETED;
                    break;
                case 3:
                    newStatus = EnrollmentStatus.CANCELLED;
                    break;
                default:
                    System.out.println(AppConstants.INVALID_OPTION);
                    return;
            }

            enrollmentService.updateEnrollmentStatus(enrollmentId, newStatus);
            System.out.println("\nEnrollment status updated to: " + newStatus.getDisplayName());

        } catch (EntityNotFoundException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void printEnrollmentDetails(Enrollment enrollment) {
        try {
            Student student = enrollmentService.getStudentForEnrollment(enrollment);
            Course course = enrollmentService.getCourseForEnrollment(enrollment);

            System.out.println("Enrollment ID: " + enrollment.getId());
            System.out.println("Student: " + student.getDisplayName() + " (ID: " + student.getId() + ")");
            System.out.println("Course: " + course.getCourseName() + " (ID: " + course.getId() + ")");
            System.out.println("Enrollment Date: " + enrollment.getEnrollmentDate());
            System.out.println("Status: " + enrollment.getStatus().getDisplayName());
        } catch (EntityNotFoundException e) {
            System.out.println("Enrollment ID: " + enrollment.getId());
            System.out.println("Student ID: " + enrollment.getStudentId());
            System.out.println("Course ID: " + enrollment.getCourseId());
            System.out.println("Enrollment Date: " + enrollment.getEnrollmentDate());
            System.out.println("Status: " + enrollment.getStatus().getDisplayName());
        }
    }

    // ==================== Utility Methods ====================

    private static int readIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a valid number.");
            }
        }
    }
}
