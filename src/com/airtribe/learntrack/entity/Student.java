package com.airtribe.learntrack.entity;

/**
 * Represents a student in the system.
 * Extends Person to demonstrate inheritance.
 * Demonstrates constructor overloading with multiple constructors.
 */
public class Student extends Person {

    private String batch;
    private boolean active;

    /**
     * Default constructor.
     */
    public Student() {
        super();
        this.active = true;
    }

    /**
     * Constructor without email (demonstrates constructor overloading).
     * @param id the unique identifier
     * @param firstName the first name
     * @param lastName the last name
     * @param batch the batch/cohort name
     */
    public Student(int id, String firstName, String lastName, String batch) {
        super(id, firstName, lastName, null);
        this.batch = batch;
        this.active = true;
    }

    /**
     * Full parameterized constructor.
     * Uses super() to call parent constructor.
     * @param id the unique identifier
     * @param firstName the first name
     * @param lastName the last name
     * @param email the email address
     * @param batch the batch/cohort name
     */
    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }

    /**
     * Overrides getDisplayName to include batch information.
     * Demonstrates polymorphism through method overriding.
     * @return the display name with batch
     */
    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " [Batch: " + batch + "]";
    }

    // Getters and Setters

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + getId() +
                ", name='" + getDisplayName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", batch='" + batch + '\'' +
                ", active=" + active +
                '}';
    }
}
