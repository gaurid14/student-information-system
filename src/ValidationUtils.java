public class ValidationUtils {
    public static boolean validateAge(Integer age){
        if(age < 0){
            System.out.println("Age must be positive");
            return false;
        }

        return true;
    }

    public static boolean validateGrade(Double grade){
        if(grade < 0 || grade > 100){
            System.out.println("Grades must be in range 0 and 100");
            return false;
        }

        return true;
    }

    public static boolean validateContact(String contact){
        if(!contact.contains("@")){
            System.out.println("Please enter a valid email id");
            return false;
        }

        return true;
    }
}
