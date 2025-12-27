package com.airtribe.learntrack.entity;

/**
 * Represents a trainer in the system.
 * Extends Person to demonstrate inheritance (even if not heavily used).
 * Shows that the Person class can be extended for different roles.
 */
public class Trainer extends Person {

    private String specialty;
    private boolean active;

    /**
     * Default constructor.
     */
    public Trainer() {
        super();
        this.active = true;
    }

    /**
     * Parameterized constructor.
     * @param id the unique identifier
     * @param firstName the first name
     * @param lastName the last name
     * @param email the email address
     * @param specialty the trainer's area of expertise
     */
    public Trainer(int id, String firstName, String lastName, String email, String specialty) {
        super(id, firstName, lastName, email);
        this.specialty = specialty;
        this.active = true;
    }

    /**
     * Overrides getDisplayName to include specialty.
     * Demonstrates polymorphism through method overriding.
     * @return the display name with specialty
     */
    @Override
    public String getDisplayName() {
        return super.getDisplayName() + " [Trainer - " + specialty + "]";
    }

    // Getters and Setters

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Trainer{" +
                "id=" + getId() +
                ", name='" + getDisplayName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", specialty='" + specialty + '\'' +
                ", active=" + active +
                '}';
    }
}
