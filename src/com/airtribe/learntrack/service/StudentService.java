package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Student;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.exception.InvalidInputException;
import com.airtribe.learntrack.repository.StudentRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;
import java.util.List;

/**
 * Service class containing business logic for Student operations.
 */
public class StudentService {

    private final StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    /**
     * Adds a new student with email.
     * @param firstName the first name
     * @param lastName the last name
     * @param email the email address
     * @param batch the batch/cohort name
     * @return the created student
     */
    public Student addStudent(String firstName, String lastName, String email, String batch) {
        validateStudentInput(firstName, lastName, batch);
        if (!InputValidator.isEmpty(email)) {
            InputValidator.validateEmail(email);
        }

        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, email, batch);
        studentRepository.add(student);
        return student;
    }

    /**
     * Adds a new student without email (method overloading).
     * @param firstName the first name
     * @param lastName the last name
     * @param batch the batch/cohort name
     * @return the created student
     */
    public Student addStudent(String firstName, String lastName, String batch) {
        validateStudentInput(firstName, lastName, batch);

        int id = IdGenerator.getNextStudentId();
        Student student = new Student(id, firstName, lastName, batch);
        studentRepository.add(student);
        return student;
    }

    /**
     * Finds a student by ID.
     * @param id the student ID
     * @return the student
     * @throws EntityNotFoundException if student not found
     */
    public Student findById(int id) {
        Student student = studentRepository.findById(id);
        if (student == null) {
            throw new EntityNotFoundException("Student", id);
        }
        return student;
    }

    /**
     * Finds a student by email.
     * @param email the email to search for
     * @return the student
     * @throws EntityNotFoundException if student not found
     */
    public Student findByEmail(String email) {
        Student student = studentRepository.findByEmail(email);
        if (student == null) {
            throw new EntityNotFoundException("Student not found with email: " + email);
        }
        return student;
    }

    /**
     * Returns all students.
     * @return list of all students
     */
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /**
     * Returns only active students.
     * @return list of active students
     */
    public List<Student> getActiveStudents() {
        return studentRepository.findAllActive();
    }

    /**
     * Updates an existing student.
     * @param id the student ID
     * @param firstName the new first name
     * @param lastName the new last name
     * @param email the new email
     * @param batch the new batch
     * @return the updated student
     */
    public Student updateStudent(int id, String firstName, String lastName, String email, String batch) {
        Student student = findById(id);

        if (!InputValidator.isEmpty(firstName)) {
            student.setFirstName(firstName);
        }
        if (!InputValidator.isEmpty(lastName)) {
            student.setLastName(lastName);
        }
        if (!InputValidator.isEmpty(email)) {
            InputValidator.validateEmail(email);
            student.setEmail(email);
        }
        if (!InputValidator.isEmpty(batch)) {
            student.setBatch(batch);
        }

        studentRepository.update(student);
        return student;
    }

    /**
     * Deactivates a student (soft delete).
     * @param id the student ID
     * @return the deactivated student
     */
    public Student deactivateStudent(int id) {
        Student student = findById(id);
        student.setActive(false);
        studentRepository.update(student);
        return student;
    }

    /**
     * Activates a student.
     * @param id the student ID
     * @return the activated student
     */
    public Student activateStudent(int id) {
        Student student = findById(id);
        student.setActive(true);
        studentRepository.update(student);
        return student;
    }

    /**
     * Checks if a student exists.
     * @param id the student ID
     * @return true if exists, false otherwise
     */
    public boolean studentExists(int id) {
        return studentRepository.exists(id);
    }

    /**
     * Gets the total count of students.
     * @return total student count
     */
    public int getStudentCount() {
        return studentRepository.count();
    }

    private void validateStudentInput(String firstName, String lastName, String batch) {
        InputValidator.validateNotEmpty(firstName, "First name");
        InputValidator.validateNotEmpty(lastName, "Last name");
        InputValidator.validateNotEmpty(batch, "Batch");
    }
}
