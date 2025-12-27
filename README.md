# LearnTrack - Student & Course Management System

A console-based Student & Course Management System built using Core Java, demonstrating fundamental Object-Oriented Programming concepts.

## Project Overview

LearnTrack allows administrators to manage:
- **Students** - Add, view, search, update, and deactivate students
- **Courses** - Add, view, search, update, and activate/deactivate courses
- **Enrollments** - Enroll students in courses, view enrollments, update enrollment status

## Features

- Menu-driven console interface
- In-memory data storage using ArrayList
- Input validation with custom exceptions
- Clean separation of concerns (Entity, Repository, Service, UI layers)

## OOP Concepts Demonstrated

| Concept | Implementation |
|---------|----------------|
| **Encapsulation** | Private fields with public getters/setters in all entity classes |
| **Inheritance** | `Person` → `Student`, `Person` → `Trainer` |
| **Polymorphism** | `getDisplayName()` method overridden in Student and Trainer |
| **Constructor Overloading** | Student class has constructors with/without email |
| **Static Members** | `IdGenerator` class with static counters and methods |
| **Method Overloading** | `addStudent()` in StudentService with different parameters |

## Project Structure

```
src/com/airtribe/learntrack/
├── Main.java                     # Application entry point & console UI
│
├── entity/                       # Data model classes
│   ├── Person.java               # Base class for people
│   ├── Student.java              # Extends Person
│   ├── Trainer.java              # Extends Person (demonstrates inheritance)
│   ├── Course.java               # Course entity
│   └── Enrollment.java           # Links students to courses
│
├── repository/                   # Data access layer (in-memory storage)
│   ├── StudentRepository.java
│   ├── CourseRepository.java
│   └── EnrollmentRepository.java
│
├── service/                      # Business logic layer
│   ├── StudentService.java
│   ├── CourseService.java
│   └── EnrollmentService.java
│
├── exception/                    # Custom exceptions
│   ├── EntityNotFoundException.java
│   └── InvalidInputException.java
│
├── util/                         # Utility classes
│   ├── IdGenerator.java          # Static ID generation
│   └── InputValidator.java       # Input validation helpers
│
├── enums/                        # Enumerations
│   └── EnrollmentStatus.java     # ACTIVE, COMPLETED, CANCELLED
│
└── constants/                    # Application constants
    └── AppConstants.java

docs/
├── Setup_Instructions.md         # JDK setup guide
├── JVM_Basics.md                 # JDK, JRE, JVM explanation
└── Design_Notes.md               # Design decisions
```

## Class Diagram

```
                    ┌─────────────────┐
                    │     Person      │
                    ├─────────────────┤
                    │ - id: int       │
                    │ - firstName     │
                    │ - lastName      │
                    │ - email         │
                    ├─────────────────┤
                    │ + getDisplayName()│
                    └────────┬────────┘
                             │
           ┌─────────────────┴─────────────────┐
           │                                   │
           ▼                                   ▼
┌─────────────────┐                 ┌─────────────────┐
│    Student      │                 │    Trainer      │
├─────────────────┤                 ├─────────────────┤
│ - batch         │                 │ - specialty     │
│ - active        │                 │ - active        │
├─────────────────┤                 ├─────────────────┤
│ + getDisplayName()│               │ + getDisplayName()│
└─────────────────┘                 └─────────────────┘

┌─────────────────┐                 ┌─────────────────┐
│     Course      │                 │   Enrollment    │
├─────────────────┤                 ├─────────────────┤
│ - id            │                 │ - id            │
│ - courseName    │◄────────────────│ - courseId      │
│ - description   │                 │ - studentId     │────►Student
│ - durationInWeeks│                │ - enrollmentDate│
│ - active        │                 │ - status        │
└─────────────────┘                 └─────────────────┘

┌─────────────────┐     ┌─────────────────┐     ┌─────────────────┐
│StudentRepository│     │ StudentService  │     │      Main       │
├─────────────────┤     ├─────────────────┤     ├─────────────────┤
│ - students: List│◄────│ - repository    │◄────│ - services      │
│ + add()         │     │ + addStudent()  │     │ + runMainMenu() │
│ + findById()    │     │ + findById()    │     │ + runStudentMenu()│
│ + findAll()     │     │ + deactivate()  │     └─────────────────┘
└─────────────────┘     └─────────────────┘

                    ┌─────────────────┐
                    │   IdGenerator   │
                    ├─────────────────┤
                    │ - studentIdCounter (static)│
                    │ - courseIdCounter (static) │
                    ├─────────────────┤
                    │ + getNextStudentId() (static)│
                    │ + getNextCourseId() (static) │
                    └─────────────────┘
```

## Prerequisites

- **JDK 8 or higher** (JDK 11+ recommended)
- Any IDE (IntelliJ IDEA, Eclipse, VS Code) or terminal

## How to Compile and Run

### Using Terminal

1. Navigate to the project root directory:
   ```bash
   cd learn-track
   ```

2. Compile all Java files:
   ```bash
   javac -d out src/com/airtribe/learntrack/**/*.java src/com/airtribe/learntrack/*.java
   ```

   Or compile step by step:
   ```bash
   mkdir -p out
   javac -d out src/com/airtribe/learntrack/enums/*.java
   javac -d out -cp out src/com/airtribe/learntrack/constants/*.java
   javac -d out -cp out src/com/airtribe/learntrack/exception/*.java
   javac -d out -cp out src/com/airtribe/learntrack/util/*.java
   javac -d out -cp out src/com/airtribe/learntrack/entity/*.java
   javac -d out -cp out src/com/airtribe/learntrack/repository/*.java
   javac -d out -cp out src/com/airtribe/learntrack/service/*.java
   javac -d out -cp out src/com/airtribe/learntrack/Main.java
   ```

3. Run the application:
   ```bash
   java -cp out com.airtribe.learntrack.Main
   ```

### Using IntelliJ IDEA

1. Open the project in IntelliJ IDEA
2. Mark `src` folder as Sources Root (right-click → Mark Directory as → Sources Root)
3. Right-click on `Main.java` → Run 'Main.main()'

## Usage

The application presents a menu-driven interface:

```
=== LearnTrack Main Menu ===
1. Student Management
2. Course Management
3. Enrollment Management
4. Exit
```

### Student Management
- Add new students (with or without email)
- View all students
- Search by ID
- Update student details
- Deactivate students (soft delete)

### Course Management
- Add new courses
- View all courses
- Search by ID
- Update course details
- Toggle course active/inactive status

### Enrollment Management
- Enroll students in courses
- View enrollments by student
- View all enrollments
- Update enrollment status (Active/Completed/Cancelled)

## Author

Built as a Core Java learning project to demonstrate OOP fundamentals.
