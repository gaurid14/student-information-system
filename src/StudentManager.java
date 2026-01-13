import java.io.*;
import java.util.ArrayList;

public class StudentManager {
    private static ArrayList<Student> students = new ArrayList<>();
    private static final String FILE_PATH = "test_data/students.txt";

    static{
        loadFromFile();
    }

    public static void addStudent(Student student){
        students.add(student);
        saveToFile();
    }

    public static boolean deleteStudent(String studentId) {

        for (int i = 0; i < students.size(); i++) {
            Student s = students.get(i);

            if (s.getStudentId().equalsIgnoreCase(studentId)) {
                students.remove(i);
                saveToFile();
                return true;
            }
        }
        return false;
    }

    public static Student searchStudent(String studentId){
        for(Student s : students){
            if(s.getStudentId().equalsIgnoreCase(studentId)){
                return s;
            }
        }

        return null;
    }

    public static void displayStudents(){
        for(Student s : students){
            System.out.println(s.getStudentId() + "\t" + s.getName() + "\t" + s.getAge() + "\t" + s.getContact() + "\t" + s.getGrade());
        }
    }

    public static boolean existingStudentID(String studentId){
        for(Student s : students){
            if(s.getStudentId().equalsIgnoreCase(studentId)){
                return true;
            }
        }
        return false;
    }

    public static void saveToFile() {
        try{
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(FILE_PATH));

            for(Student s : students){
                String line = s.getStudentId() + "," + s.getName() + "," + s.getAge() + "," + s.getContact() + "," + s.getGrade();
                bufferedWriter.write(line);
                bufferedWriter.newLine();
            }
            bufferedWriter.close();
        }
        catch(IOException e){
            System.out.println("Error saving data to file");
        }
    }

    public static void loadFromFile(){
        try{
            BufferedReader bufferedReader = new BufferedReader(new FileReader(FILE_PATH));
            String line;

            while((line = bufferedReader.readLine()) != null){
                if(line.trim().isEmpty()){
                    continue;
                }

                String[] data = line.split(",");

                String studentId = data[0];
                String name = data[1];
                Integer age = Integer.valueOf(data[2]);
                String contact = data[3];
                Double grade = Double.valueOf(data[4]);

                Student student = new Student(name, age, studentId, contact, grade);
                students.add(student);
            }

            bufferedReader.close();

        } catch (FileNotFoundException e) {
            System.out.println("Error loading file");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
