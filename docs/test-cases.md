# Test Cases
Student Information System

---

## Test Case 1: Add New Student (Valid Input)

**Input:**
- Student ID: S001
- Name: John Doe
- Age: 20
- Grade: 85.5
- Contact: john@email.com

**Expected Output:**
- Student added successfully
- Student appears in the student list
- Data saved to file

**Result:** Pass

---

## Test Case 2: Add Student with Invalid Age

**Input:**
- Age: -5

**Expected Output:**
- Error message: "Age must be positive"
- Student not added

**Result:** Pass

---

## Test Case 3: Add Student with Invalid Grade

**Input:**
- Grade: 120

**Expected Output:**
- Error message: "Grade must be in range 0 and 100"
- Student not added

**Result:** Pass

---

## Test Case 4: Add Student with Invalid Contact

**Input:**
- Contact: 1234567890

**Expected Output:**
- Error message: "Please enter a valid email id"
- Student not added

**Result:** Pass

---

## Test Case 5: View All Students

**Input:**
- Select menu option 5

**Expected Output:**
- Displays all stored student records in tabular format

**Result:** Pass

---

## Test Case 6: Search Existing Student

**Input:**
- Student ID: S001

**Expected Output:**
- Student details displayed correctly

**Result:** Pass

---

## Test Case 7: Search Non-Existing Student

**Input:**
- Student ID: S999

**Expected Output:**
- Message: "Student not found"

**Result:** Pass

---

## Test Case 8: Update Student Name

**Input:**
- Student ID: S001
- New Name: John Smith

**Expected Output:**
- Student name updated successfully
- Change reflected in file

**Result:** Pass

---

## Test Case 9: Delete Existing Student

**Input:**
- Student ID: S001

**Expected Output:**
- Student deleted successfully
- Record removed from file

**Result:** Pass

---

## Test Case 10: Delete Non-Existing Student

**Input:**
- Student ID: S999

**Expected Output:**
- Message: "Student not found"

**Result:** Pass

---

## Test Case 11: Invalid Menu Input

**Input:**
- Menu choice: abc

**Expected Output:**
- Error message displayed
- Program continues running

**Result:** Pass

---

## Test Case 12: Data Persistence Check

**Steps:**
1. Add student
2. Exit application
3. Restart application
4. View all students

**Expected Output:**
- Previously added student data is loaded and displayed

**Result:** Pass
