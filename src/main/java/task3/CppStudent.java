package task3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class CppStudent implements Student {

    @Value("Oleg")
    private String name;

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getKnowledge() {
        return "C++";
    }
}