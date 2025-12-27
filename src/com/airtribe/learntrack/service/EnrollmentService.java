package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.EnrollmentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import java.util.List;

/**
 * Service class containing business logic for Enrollment operations.
 */
public class EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final StudentService studentService;
    private final CourseService courseService;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                            StudentService studentService,
                            CourseService courseService) {
        this.enrollmentRepository = enrollmentRepository;
        this.studentService = studentService;
        this.courseService = courseService;
    }

    /**
     * Enrolls a student in a course.
     * @param studentId the student ID
     * @param courseId the course ID
     * @return the created enrollment
     */
    public Enrollment enrollStudent(int studentId, int courseId) {
        // Validate student exists and is active
        Student student = studentService.findById(studentId);
        if (!student.isActive()) {
            throw new InvalidInputException("Student", "is not active");
        }

        // Validate course exists and is active
        Course course = courseService.findById(courseId);
        if (!course.isActive()) {
            throw new InvalidInputException("Course", "is not active");
        }

        // Check if already enrolled with ACTIVE status
        Enrollment existing = enrollmentRepository.findByStudentAndCourse(studentId, courseId);
        if (existing != null && existing.getStatus() == EnrollmentStatus.ACTIVE) {
            throw new InvalidInputException("Enrollment", "Student is already enrolled in this course");
        }

        int id = IdGenerator.getNextEnrollmentId();
        Enrollment enrollment = new Enrollment(id, studentId, courseId);
        enrollmentRepository.add(enrollment);
        return enrollment;
    }

    /**
     * Finds an enrollment by ID.
     * @param id the enrollment ID
     * @return the enrollment
     * @throws EntityNotFoundException if enrollment not found
     */
    public Enrollment findById(int id) {
        Enrollment enrollment = enrollmentRepository.findById(id);
        if (enrollment == null) {
            throw new EntityNotFoundException("Enrollment", id);
        }
        return enrollment;
    }

    /**
     * Gets all enrollments for a student.
     * @param studentId the student ID
     * @return list of enrollments
     */
    public List<Enrollment> getEnrollmentsByStudent(int studentId) {
        // Validate student exists
        studentService.findById(studentId);
        return enrollmentRepository.findByStudentId(studentId);
    }

    /**
     * Gets all enrollments for a course.
     * @param courseId the course ID
     * @return list of enrollments
     */
    public List<Enrollment> getEnrollmentsByCourse(int courseId) {
        // Validate course exists
        courseService.findById(courseId);
        return enrollmentRepository.findByCourseId(courseId);
    }

    /**
     * Gets all enrollments.
     * @return list of all enrollments
     */
    public List<Enrollment> getAllEnrollments() {
        return enrollmentRepository.findAll();
    }

    /**
     * Updates the status of an enrollment.
     * @param enrollmentId the enrollment ID
     * @param status the new status
     * @return the updated enrollment
     */
    public Enrollment updateEnrollmentStatus(int enrollmentId, EnrollmentStatus status) {
        Enrollment enrollment = findById(enrollmentId);
        enrollment.setStatus(status);
        enrollmentRepository.update(enrollment);
        return enrollment;
    }

    /**
     * Marks an enrollment as completed.
     * @param enrollmentId the enrollment ID
     * @return the updated enrollment
     */
    public Enrollment completeEnrollment(int enrollmentId) {
        return updateEnrollmentStatus(enrollmentId, EnrollmentStatus.COMPLETED);
    }

    /**
     * Cancels an enrollment.
     * @param enrollmentId the enrollment ID
     * @return the updated enrollment
     */
    public Enrollment cancelEnrollment(int enrollmentId) {
        return updateEnrollmentStatus(enrollmentId, EnrollmentStatus.CANCELLED);
    }

    /**
     * Gets the student details for an enrollment.
     * @param enrollment the enrollment
     * @return the student
     */
    public Student getStudentForEnrollment(Enrollment enrollment) {
        return studentService.findById(enrollment.getStudentId());
    }

    /**
     * Gets the course details for an enrollment.
     * @param enrollment the enrollment
     * @return the course
     */
    public Course getCourseForEnrollment(Enrollment enrollment) {
        return courseService.findById(enrollment.getCourseId());
    }

    /**
     * Gets the total count of enrollments.
     * @return total enrollment count
     */
    public int getEnrollmentCount() {
        return enrollmentRepository.count();
    }
}
