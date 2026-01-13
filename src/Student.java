public class Student {

    // Attributes
    private String name;
    private Integer age;
    private String studentId;
    private String contact;
    private Double grade;

    public Student(String name, Integer age, String studentId, String contact, Double grade){
        this.name = name;
        this.age = age;
        this.studentId = studentId;
        this. contact = contact;
        this.grade = grade;
    }

    // Getters
    public String getName(){
        return name;
    }

    public Integer getAge(){
        return age;
    }

    public String getStudentId(){
        return studentId;
    }

    public String getContact(){
        return contact;
    }

    public Double getGrade(){
        return grade;
    }

    // Setters
    public void setName(String name){
        this.name = name;
    }

    public void setAge(Integer age) {
        if(ValidationUtils.validateAge(age)){
            this.age = age;
        }
    }

    public void setStudentId(String studentId){
        this.studentId = studentId;
    }

    public void setContact(String contact){
        if(ValidationUtils.validateContact(contact)){
            this.contact = contact;
        }
    }

    public void setGrade(Double grade){
        if(ValidationUtils.validateGrade(grade)){
            this.grade = grade;
        }
    }
}

