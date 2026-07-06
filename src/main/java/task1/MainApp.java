package task1;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        ClassPathXmlApplicationContext context = new ClassPathXmlApplicationContext("appContext.xml");
        Department department = context.getBean("department", Department.class);
        department.displayInfo();
        context.close();
    }
}