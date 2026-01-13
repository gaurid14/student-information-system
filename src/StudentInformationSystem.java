import java.io.IOException;
import java.util.Scanner;

public class StudentInformationSystem {
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) throws IOException {

        while(true){
            System.out.println("\n====Student Information System====");
            System.out.println("1. Add new student");
            System.out.println("2. Delete existing student");
            System.out.println("3. Update existing student");
            System.out.println("4. Search a student");
            System.out.println("5. View all students");
            System.out.println("6. Exit");

            System.out.println("Enter number from 1-6 depending on operation you want to perform: ");
            int choice;
            try {
                choice = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Please enter a valid number (1-6).");
                sc.nextLine(); // clear invalid input
                continue;
            }

            switch(choice){
                case 1:
                    addStudentMenu();
                    break;

                case 2:
                    deleteStudentMenu();
                    break;

                case 3:
                    updateStudentMenu();
                    StudentManager.saveToFile();
                    break;

                case 4:
                    searchStudentMenu();
                    break;

                case 5:
                    StudentManager.displayStudents();
                    break;

                case 6:
                    System.out.println("Exiting student information system...");
                    return;

                default:
                    System.out.println("Invalid choice. please select options from 1-6");
            }
        }
    }

    private static void addStudentMenu(){
        System.out.println("Enter student id: ");
        String studentId = sc.next();
        sc.nextLine(); // clears buffer

        if(StudentManager.existingStudentID(studentId)){
            System.out.println("Student with this studentId already exists");
            return;
        }

        System.out.println("Enter student name: ");
        String name = sc.nextLine();

        System.out.println("Enter student age: ");
        Integer age = sc.nextInt();
        sc.nextLine(); // clears buffer

        if (!ValidationUtils.validateAge(age)) {
            return; // STOP adding student
        }

        System.out.println("Enter student contact: ");
        String contact = sc.nextLine();

        if (!ValidationUtils.validateContact(contact)) {
            return;
        }

        System.out.println("Enter student grade: ");
        Double grade = sc.nextDouble();

        if (!ValidationUtils.validateGrade(grade)) {
            return;
        }

        Student student = new Student(name, age, studentId, contact, grade);

        StudentManager.addStudent(student);
    }

    private static void deleteStudentMenu(){
        System.out.println("Enter student id: ");
        String studentId = sc.next();

        if(StudentManager.deleteStudent(studentId)){
            System.out.println("Student with student id " + studentId + " deleted successfully!!");
        }else{
            System.out.println("Student not found");
        }
    }

    private static void updateStudentMenu(){
        System.out.println("Enter student id of student whose details need to be updated: ");
        String studentId = sc.next();
        Student student = StudentManager.searchStudent(studentId);

        if(student == null){
            System.out.println("Student not found");
            return;
        }

        System.out.println("Which detail do you want to update: \n1. Name\n2. Age\n3. Contact\n4. Grade");
        int ch = sc.nextInt();
        sc.nextLine();

        switch(ch){
            case 1:
                System.out.println("Enter updated name: ");
                String name = sc.nextLine();
                student.setName(name);
                break;

            case 2:
                System.out.println("Enter updated age: ");
                Integer age = sc.nextInt();
                if(ValidationUtils.validateAge(age)) {
                    student.setAge(age);
                }
                break;

            case 3:
                System.out.println("Enter updated contact: ");
                String contact = sc.next();
                if(ValidationUtils.validateContact(contact)){
                    student.setContact(contact);
                }
                break;

            case 4:
                System.out.println("Enter updated grade: ");
                Double grade = sc.nextDouble();
                if(ValidationUtils.validateGrade(grade)){
                    student.setGrade(grade);
                }
                break;

            default:
                System.out.println("Invalid option");
        }

        System.out.println("Student details updated successfully!!");

    }

    private static void searchStudentMenu(){
        System.out.println("Enter student id to retrieve details: ");
        String studentId = sc.next();

        Student student = StudentManager.searchStudent(studentId);

        if(student == null){
            System.out.println("Student not found");
            return;
        }

        System.out.println("Student ID: " + student.getStudentId() + "\nName: " + student.getName() + "\nAge: " + student.getAge()
        + "\nContact: " + student.getContact() + "\nGrade: " + student.getGrade());
    }
}