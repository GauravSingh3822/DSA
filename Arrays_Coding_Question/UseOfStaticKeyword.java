package Arrays_Coding_Question;

class Student{
    private int studentId;
    private String name;
    public static final String schoolName="NexDew";

    public Student(int studentId, String name) {
        this.studentId = studentId;
        this.name = name;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
public class UseOfStaticKeyword {
    public static void main(String[] args) {
        Student student = new Student(101,"Ajay");
        Student student1 = new Student(102,"Vijay");
        student1.setName("Ravi");
        System.out.println(student.getStudentId());
        System.out.println(student.getName());

        System.out.println(Student.schoolName);


        System.out.println("===========================");
        System.out.println(student1.getStudentId() +" "+student1.getName()+" "+Student.schoolName);

    }
}
