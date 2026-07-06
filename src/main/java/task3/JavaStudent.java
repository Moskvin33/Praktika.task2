package task3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("bestStudent")
public class JavaStudent implements Student {

    // Имя задаётся через Spring, а не жёстко в коде
    @Value("Misha")
    private String name;

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getKnowledge() {
        return "Java coder";
    }
}