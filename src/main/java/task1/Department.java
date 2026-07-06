package task1;
public class Department {
    private Student student;

    public Department(Student student) {
        this.student = student;
    }
    public void setStudent(Student student) { this.student = student; }

    public void displayInfo() {
        System.out.println("Student: " + student.getName());
        System.out.println("Can coding on: " + student.getKnowledge());
    }
}