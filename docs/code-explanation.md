# Code Explanation
Student Information System

---

## Overview
The Student Information System is a console-based Java application designed using core Java concepts. The application follows a simple layered structure to separate concerns such as user interaction, business logic, data representation, validation, and persistence.

---

## Architecture Overview

The project is divided into the following components:

- **StudentInformationSystem** – User Interface (UI) and program entry point
- **StudentManager** – Business logic and data management
- **Student** – Model class representing student data
- **ValidationUtils** – Utility class for input validation
- **students.txt** – File used for persistent storage

This separation improves readability, maintainability, and scalability.

---

## Class Descriptions

---

### 1. StudentInformationSystem.java
**Purpose:**  
Acts as the main entry point and user interface of the application.

**Responsibilities:**
- Displays menu options
- Accepts user input using `Scanner`
- Calls appropriate methods from `StudentManager`
- Handles invalid input using exception handling

**Key Concepts Used:**
- `while` loop for menu repetition
- `switch-case` for menu selection
- `try-catch` for handling invalid numeric inputs

---

### 2. Student.java
**Purpose:**  
Represents a student entity.

**Attributes:**
- studentId
- name
- age
- contact
- grade

**Design Decisions:**
- All fields are declared `private` to ensure encapsulation
- Public getters are used to read data
- Public setters are used to update existing data with validation

**Why setters are used only for updates:**
- During creation, a constructor ensures complete initialization
- During updates, setters allow controlled modification with validation

---

### 3. StudentManager.java
**Purpose:**  
Handles all business logic and data operations.

**Responsibilities:**
- Stores students in an `ArrayList`
- Adds, deletes, searches, and displays student records
- Manages file persistence (load and save)

**Data Structure Used:**
- `ArrayList<Student>`

**Reason for using ArrayList:**
- Dynamic resizing
- Easy iteration
- Suitable for small to medium datasets
- Beginner-friendly and efficient for this use case

---

## File Persistence Logic

### loadFromFile()
- Executes once when the program starts
- Reads student data from `students.txt`
- Converts each line into a `Student` object
- Loads data into the `ArrayList`

### saveToFile()
- Writes all student records from memory to `students.txt`
- Called after:
    - Add operation
    - Update operation
    - Delete operation

**Persistence Principle:**
- File → Memory (load)
- Memory → File (save)

---

## ValidationUtils.java
**Purpose:**  
Centralizes validation logic.

**Validations Implemented:**
- Age must be positive
- Grade must be in range 0 and 100
- Contact must be a valid email ID

**Why a separate validation class:**
- Reusability
- Cleaner code
- Separation of concerns

---

## Error Handling
- Invalid numeric inputs handled using `try-catch`
- Scanner buffer issues handled using `nextLine()`
- File not found handled gracefully with user-friendly messages

---

## Conclusion
The application demonstrates proper use of core Java concepts such as OOP, collections, file handling, exception handling, and input validation. The modular structure ensures the code is easy to understand, maintain, and extend in the future.
