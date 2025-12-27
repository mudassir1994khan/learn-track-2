package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Enrollment;
import com.airtribe.learntrack.enums.EnrollmentStatus;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository class for managing Enrollment data in-memory.
 * Uses ArrayList to store Enrollment objects.
 */
public class EnrollmentRepository {

    private final ArrayList<Enrollment> enrollments;

    public EnrollmentRepository() {
        this.enrollments = new ArrayList<>();
    }

    /**
     * Adds a new enrollment to the repository.
     * @param enrollment the enrollment to add
     */
    public void add(Enrollment enrollment) {
        enrollments.add(enrollment);
    }

    /**
     * Finds an enrollment by its ID.
     * @param id the enrollment ID
     * @return the enrollment, or null if not found
     */
    public Enrollment findById(int id) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getId() == id) {
                return enrollment;
            }
        }
        return null;
    }

    /**
     * Finds all enrollments for a specific student.
     * @param studentId the student ID
     * @return list of enrollments for the student
     */
    public List<Enrollment> findByStudentId(int studentId) {
        ArrayList<Enrollment> result = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId) {
                result.add(enrollment);
            }
        }
        return result;
    }

    /**
     * Finds all enrollments for a specific course.
     * @param courseId the course ID
     * @return list of enrollments for the course
     */
    public List<Enrollment> findByCourseId(int courseId) {
        ArrayList<Enrollment> result = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getCourseId() == courseId) {
                result.add(enrollment);
            }
        }
        return result;
    }

    /**
     * Finds an enrollment for a specific student and course combination.
     * @param studentId the student ID
     * @param courseId the course ID
     * @return the enrollment, or null if not found
     */
    public Enrollment findByStudentAndCourse(int studentId, int courseId) {
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStudentId() == studentId && enrollment.getCourseId() == courseId) {
                return enrollment;
            }
        }
        return null;
    }

    /**
     * Finds all enrollments with a specific status.
     * @param status the enrollment status
     * @return list of enrollments with the given status
     */
    public List<Enrollment> findByStatus(EnrollmentStatus status) {
        ArrayList<Enrollment> result = new ArrayList<>();
        for (Enrollment enrollment : enrollments) {
            if (enrollment.getStatus() == status) {
                result.add(enrollment);
            }
        }
        return result;
    }

    /**
     * Returns all enrollments.
     * @return list of all enrollments
     */
    public List<Enrollment> findAll() {
        return new ArrayList<>(enrollments);
    }

    /**
     * Updates an existing enrollment.
     * @param enrollment the enrollment with updated data
     * @return true if updated, false if not found
     */
    public boolean update(Enrollment enrollment) {
        for (int i = 0; i < enrollments.size(); i++) {
            if (enrollments.get(i).getId() == enrollment.getId()) {
                enrollments.set(i, enrollment);
                return true;
            }
        }
        return false;
    }

    /**
     * Removes an enrollment by ID.
     * @param id the enrollment ID
     * @return true if removed, false if not found
     */
    public boolean delete(int id) {
        for (int i = 0; i < enrollments.size(); i++) {
            if (enrollments.get(i).getId() == id) {
                enrollments.remove(i);
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if an enrollment exists by ID.
     * @param id the enrollment ID
     * @return true if exists, false otherwise
     */
    public boolean exists(int id) {
        return findById(id) != null;
    }

    /**
     * Returns the total count of enrollments.
     * @return total enrollment count
     */
    public int count() {
        return enrollments.size();
    }
}
