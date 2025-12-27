package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Student;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository class for managing Student data in-memory.
 * Uses ArrayList to store Student objects.
 */
public class StudentRepository {

    private final ArrayList<Student> students;

    public StudentRepository() {
        this.students = new ArrayList<>();
    }

    /**
     * Adds a new student to the repository.
     * @param student the student to add
     */
    public void add(Student student) {
        students.add(student);
    }

    /**
     * Finds a student by their ID.
     * @param id the student ID
     * @return the student, or null if not found
     */
    public Student findById(int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return student;
            }
        }
        return null;
    }

    /**
     * Finds a student by their email.
     * @param email the email to search for
     * @return the student, or null if not found
     */
    public Student findByEmail(String email) {
        for (Student student : students) {
            if (email != null && email.equalsIgnoreCase(student.getEmail())) {
                return student;
            }
        }
        return null;
    }

    /**
     * Returns all students.
     * @return list of all students
     */
    public List<Student> findAll() {
        return new ArrayList<>(students);
    }

    /**
     * Returns only active students.
     * @return list of active students
     */
    public List<Student> findAllActive() {
        ArrayList<Student> activeStudents = new ArrayList<>();
        for (Student student : students) {
            if (student.isActive()) {
                activeStudents.add(student);
            }
        }
        return activeStudents;
    }

    /**
     * Updates an existing student.
     * @param student the student with updated data
     * @return true if updated, false if not found
     */
    public boolean update(Student student) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == student.getId()) {
                students.set(i, student);
                return true;
            }
        }
        return false;
    }

    /**
     * Removes a student by ID.
     * @param id the student ID
     * @return true if removed, false if not found
     */
    public boolean delete(int id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId() == id) {
                students.remove(i);
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if a student exists by ID.
     * @param id the student ID
     * @return true if exists, false otherwise
     */
    public boolean exists(int id) {
        return findById(id) != null;
    }

    /**
     * Returns the total count of students.
     * @return total student count
     */
    public int count() {
        return students.size();
    }
}
