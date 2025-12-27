# Design Notes

This document explains the key design decisions made in the LearnTrack project.

## Why ArrayList Instead of Array?

### Arrays

Arrays in Java have a **fixed size** that must be defined at creation time:

```java
Student[] students = new Student[100]; // Fixed size of 100
```

**Limitations:**
- Cannot grow or shrink after creation
- If you need more space, you must create a new larger array and copy elements
- If you allocate too much, you waste memory
- No built-in methods for common operations (add, remove, search)

### ArrayList

ArrayList is a **dynamic** collection that grows automatically:

```java
ArrayList<Student> students = new ArrayList<>();
students.add(new Student(...)); // Grows as needed
```

**Advantages:**
- Automatically resizes when elements are added
- Built-in methods: `add()`, `remove()`, `get()`, `size()`, `contains()`
- Implements the List interface for flexibility
- No wasted memory - only uses what's needed

### In This Project

We chose ArrayList because:
1. We don't know how many students/courses will be added
2. We need to add and remove items dynamically
3. Built-in methods simplify CRUD operations
4. More readable and maintainable code

```java
// In StudentRepository.java
private final ArrayList<Student> students = new ArrayList<>();

public void add(Student student) {
    students.add(student);  // Simple! No size management needed
}
```

## Where Static Members Are Used and Why

Static members belong to the **class** rather than any instance. We use them in specific scenarios:

### 1. IdGenerator - Static Counters

```java
public class IdGenerator {
    private static int studentIdCounter = 0;

    public static int getNextStudentId() {
        return ++studentIdCounter;
    }
}
```

**Why static?**
- We need **one** counter for ALL students in the entire application
- If counters were instance variables, each IdGenerator object would have its own counter
- Static ensures uniqueness across the application
- Called without creating an object: `IdGenerator.getNextStudentId()`

### 2. AppConstants - Application-Wide Constants

```java
public class AppConstants {
    public static final String APP_NAME = "LearnTrack";
    public static final String INVALID_OPTION = "Invalid option...";
}
```

**Why static?**
- Constants don't change and don't belong to any particular instance
- Memory efficient - stored once, not per object
- Accessed directly: `AppConstants.APP_NAME`

### 3. InputValidator - Utility Methods

```java
public class InputValidator {
    public static void validateNotEmpty(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new InvalidInputException(...);
        }
    }
}
```

**Why static?**
- Utility methods that don't depend on any instance state
- No need to create an InputValidator object just to validate input
- Called directly: `InputValidator.validateNotEmpty(name, "Name")`

## Where Inheritance Is Used and What Was Gained

### Class Hierarchy

```
Person (base class)
├── Student (extends Person)
└── Trainer (extends Person)
```

### What We Gained

#### 1. Code Reuse

Common fields and methods are defined once in `Person`:

```java
public class Person {
    private int id;
    private String firstName;
    private String lastName;
    private String email;

    public String getDisplayName() {
        return firstName + " " + lastName;
    }
}
```

Both `Student` and `Trainer` inherit these without duplicating code.

#### 2. Consistency

All person-like entities share the same base structure. If we add a new field (like `phoneNumber`) to Person, all subclasses automatically get it.

#### 3. Polymorphism

We can override methods to provide specialized behavior:

```java
// In Person.java
public String getDisplayName() {
    return firstName + " " + lastName;
}

// In Student.java (overrides)
@Override
public String getDisplayName() {
    return super.getDisplayName() + " [Batch: " + batch + "]";
}

// In Trainer.java (overrides)
@Override
public String getDisplayName() {
    return super.getDisplayName() + " [Trainer - " + specialty + "]";
}
```

**Benefits:**
- Same method call (`getDisplayName()`) produces context-appropriate output
- Code that works with `Person` also works with `Student` and `Trainer`
- Easy to extend - adding new person types requires minimal changes

#### 4. Constructor Chaining

Subclasses use `super()` to call parent constructor:

```java
public Student(int id, String firstName, String lastName, String email, String batch) {
    super(id, firstName, lastName, email);  // Initialize Person fields
    this.batch = batch;                      // Initialize Student-specific field
}
```

This ensures consistent initialization across the hierarchy.

## Layered Architecture

### Why Separate Layers?

```
Main.java (UI Layer)
    ↓
Services (Business Logic Layer)
    ↓
Repositories (Data Access Layer)
    ↓
Entities (Data Model)
```

### Benefits

1. **Separation of Concerns**: Each layer has one responsibility
2. **Testability**: Services can be tested without UI; Repositories can be tested without Services
3. **Maintainability**: Changes to data storage don't affect business logic
4. **Flexibility**: Easy to swap implementations (e.g., switch from ArrayList to database)

### Example Flow

When user adds a student:

```
Main.java
    → reads user input
    → calls studentService.addStudent(...)

StudentService
    → validates input
    → generates ID
    → creates Student object
    → calls studentRepository.add(...)

StudentRepository
    → adds to ArrayList
```

Each layer focuses on its specific responsibility.
