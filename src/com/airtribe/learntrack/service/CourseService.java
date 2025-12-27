package com.airtribe.learntrack.service;

import com.airtribe.learntrack.entity.Course;
import com.airtribe.learntrack.exception.EntityNotFoundException;
import com.airtribe.learntrack.repository.CourseRepository;
import com.airtribe.learntrack.util.IdGenerator;
import com.airtribe.learntrack.util.InputValidator;
import java.util.List;

/**
 * Service class containing business logic for Course operations.
 */
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    /**
     * Adds a new course.
     * @param courseName the course name
     * @param description the course description
     * @param durationInWeeks the duration in weeks
     * @return the created course
     */
    public Course addCourse(String courseName, String description, int durationInWeeks) {
        InputValidator.validateNotEmpty(courseName, "Course name");
        InputValidator.validatePositive(durationInWeeks, "Duration");

        int id = IdGenerator.getNextCourseId();
        Course course = new Course(id, courseName, description, durationInWeeks);
        courseRepository.add(course);
        return course;
    }

    /**
     * Finds a course by ID.
     * @param id the course ID
     * @return the course
     * @throws EntityNotFoundException if course not found
     */
    public Course findById(int id) {
        Course course = courseRepository.findById(id);
        if (course == null) {
            throw new EntityNotFoundException("Course", id);
        }
        return course;
    }

    /**
     * Finds a course by name.
     * @param name the course name to search for
     * @return the course
     * @throws EntityNotFoundException if course not found
     */
    public Course findByName(String name) {
        Course course = courseRepository.findByName(name);
        if (course == null) {
            throw new EntityNotFoundException("Course not found with name: " + name);
        }
        return course;
    }

    /**
     * Returns all courses.
     * @return list of all courses
     */
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    /**
     * Returns only active courses.
     * @return list of active courses
     */
    public List<Course> getActiveCourses() {
        return courseRepository.findAllActive();
    }

    /**
     * Updates an existing course.
     * @param id the course ID
     * @param courseName the new course name
     * @param description the new description
     * @param durationInWeeks the new duration
     * @return the updated course
     */
    public Course updateCourse(int id, String courseName, String description, int durationInWeeks) {
        Course course = findById(id);

        if (!InputValidator.isEmpty(courseName)) {
            course.setCourseName(courseName);
        }
        if (!InputValidator.isEmpty(description)) {
            course.setDescription(description);
        }
        if (durationInWeeks > 0) {
            course.setDurationInWeeks(durationInWeeks);
        }

        courseRepository.update(course);
        return course;
    }

    /**
     * Deactivates a course.
     * @param id the course ID
     * @return the deactivated course
     */
    public Course deactivateCourse(int id) {
        Course course = findById(id);
        course.setActive(false);
        courseRepository.update(course);
        return course;
    }

    /**
     * Activates a course.
     * @param id the course ID
     * @return the activated course
     */
    public Course activateCourse(int id) {
        Course course = findById(id);
        course.setActive(true);
        courseRepository.update(course);
        return course;
    }

    /**
     * Toggles the active status of a course.
     * @param id the course ID
     * @return the updated course
     */
    public Course toggleCourseStatus(int id) {
        Course course = findById(id);
        course.setActive(!course.isActive());
        courseRepository.update(course);
        return course;
    }

    /**
     * Checks if a course exists.
     * @param id the course ID
     * @return true if exists, false otherwise
     */
    public boolean courseExists(int id) {
        return courseRepository.exists(id);
    }

    /**
     * Gets the total count of courses.
     * @return total course count
     */
    public int getCourseCount() {
        return courseRepository.count();
    }
}
