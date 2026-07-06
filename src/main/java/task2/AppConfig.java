package task2;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.ComponentScan;

@Configuration
@ComponentScan(basePackages = "task2")
public class AppConfig {
    @Bean
    public Student firstStudent() { return new JavaStudent("Misha"); }

    @Bean
    public Student secondStudent() { return new PythonStudent("Masha"); }

    @Bean
    public Student cppStudent() { return new CppStudent("Oleg"); } // Новый бин
}