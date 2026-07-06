package task3;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Department {
    private Student student;

    // Внедряем конкретного студента по имени бина
    @Autowired
    public void setStudent(@Qualifier("bestStudent") Student student) {
        this.student = student;
    }

    public void displayInfo() {
        System.out.println("Student: " + student.getName());
        System.out.println("Can coding on: " + student.getKnowledge());
    }
}