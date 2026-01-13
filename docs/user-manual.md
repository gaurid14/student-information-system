# User Manual
Student Information System

---

## Introduction
The Student Information System is a console-based Java application designed to manage student records efficiently. 
It allows users to add, view, search, update, and delete student information through a menu-driven interface. 
The system also supports data persistence using a text file so that records are retained between program executions.

This manual explains how to use the application and its features.

---

## System Requirements
- Java Development Kit (JDK) 8 or above
- Command line / Terminal or any Java-supported IDE
- Operating System: Windows / Linux / macOS

---

## Starting the Application
1. Compile the Java source files.
2. Run the `StudentInformationSystem` class.
3. The main menu will be displayed on the console.

---

## Main Menu
When the application starts, the following menu is displayed:

==== Student Information System ====

1. Add new student
2. Delete existing student
3. Update existing student
4. Search a student
5. View all students
6. Exit    


Enter a number between **1 and 6** to perform the desired operation.

---

## Feature Descriptions

---

### 1. Add New Student
Allows the user to add a new student record.

**Steps:**
1. Select option `1` from the menu.
2. Enter the following details when prompted:
    - Student ID
    - Name
    - Age
    - Grade
    - Contact (Email ID)
3. The system validates the input.
4. If valid, the student is added successfully.

**Output:**
Student added successfully!

---

### 2. Delete Existing Student
Deletes a student record using the student ID.

**Steps:**
1. Select option `2`.
2. Enter the student ID.
3. If the student exists, the record is deleted.

**Output:**

Student deleted successfully!

If the student does not exist:
Student not found.

---

### 3. Update Existing Student
Updates details of an existing student.

**Steps:**
1. Select option `3`.
2. Enter the student ID.
3. Choose which detail to update:
    - Name
    - Age
    - Contact
    - Grade
4. Enter the new value.
5. The updated information is saved.

**Output:**

Student details updated successfully!

---

### 4. Search a Student
Searches for a student using the student ID.

**Steps:**
1. Select option `4`.
2. Enter the student ID.
3. The student details are displayed if found.

**Output Example:**

Student ID: S001
Name: John Doe
Age: 20
Grade: 85.5
Contact: john@email.com

---

### 5. View All Students
Displays all student records stored in the system.

**Steps:**
1. Select option `5`.
2. All students are displayed in a formatted table.

**Output Example:**

ID    Name      Age Grade  Contact
S001 John Doe   20  85.50  john@email.com
S002 Jane Smith 21  90.00  jane@email.com


If no students are available:

No students available.

---

### 6. Exit
Exits the application safely.

**Steps:**
1. Select option `6`.
2. The program terminates.

**Output:**

Exiting student information system...

---

## Input Validation Rules
- Age must be a positive number.
- Grade must be between 0 and 100.
- Contact must be a valid email ID.
- Invalid numeric inputs are handled gracefully without crashing the program.

---

## Data Persistence
- Student data is stored in a text file (`students.txt`) inside the `test_data` folder.
- Data is automatically:
    - Loaded when the application starts
    - Saved after every add, update, or delete operation

---

## Error Handling
- Invalid menu choices are handled with user-friendly messages.
- Non-numeric inputs for numeric fields are safely handled.
- File-related errors are handled without terminating the application.

---

## Conclusion
The Student Information System provides a simple and efficient way to manage student records using core Java concepts. The application ensures data consistency, validation, and persistence while maintaining a clean and easy-to-use interface.
