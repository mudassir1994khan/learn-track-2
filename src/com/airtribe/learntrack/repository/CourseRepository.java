package com.airtribe.learntrack.repository;

import com.airtribe.learntrack.entity.Course;
import java.util.ArrayList;
import java.util.List;

/**
 * Repository class for managing Course data in-memory.
 * Uses ArrayList to store Course objects.
 */
public class CourseRepository {

    private final ArrayList<Course> courses;

    public CourseRepository() {
        this.courses = new ArrayList<>();
    }

    /**
     * Adds a new course to the repository.
     * @param course the course to add
     */
    public void add(Course course) {
        courses.add(course);
    }

    /**
     * Finds a course by its ID.
     * @param id the course ID
     * @return the course, or null if not found
     */
    public Course findById(int id) {
        for (Course course : courses) {
            if (course.getId() == id) {
                return course;
            }
        }
        return null;
    }

    /**
     * Finds a course by its name.
     * @param name the course name to search for
     * @return the course, or null if not found
     */
    public Course findByName(String name) {
        for (Course course : courses) {
            if (name != null && name.equalsIgnoreCase(course.getCourseName())) {
                return course;
            }
        }
        return null;
    }

    /**
     * Returns all courses.
     * @return list of all courses
     */
    public List<Course> findAll() {
        return new ArrayList<>(courses);
    }

    /**
     * Returns only active courses.
     * @return list of active courses
     */
    public List<Course> findAllActive() {
        ArrayList<Course> activeCourses = new ArrayList<>();
        for (Course course : courses) {
            if (course.isActive()) {
                activeCourses.add(course);
            }
        }
        return activeCourses;
    }

    /**
     * Updates an existing course.
     * @param course the course with updated data
     * @return true if updated, false if not found
     */
    public boolean update(Course course) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId() == course.getId()) {
                courses.set(i, course);
                return true;
            }
        }
        return false;
    }

    /**
     * Removes a course by ID.
     * @param id the course ID
     * @return true if removed, false if not found
     */
    public boolean delete(int id) {
        for (int i = 0; i < courses.size(); i++) {
            if (courses.get(i).getId() == id) {
                courses.remove(i);
                return true;
            }
        }
        return false;
    }

    /**
     * Checks if a course exists by ID.
     * @param id the course ID
     * @return true if exists, false otherwise
     */
    public boolean exists(int id) {
        return findById(id) != null;
    }

    /**
     * Returns the total count of courses.
     * @return total course count
     */
    public int count() {
        return courses.size();
    }
}
