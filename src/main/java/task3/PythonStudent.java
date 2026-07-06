package task3;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class PythonStudent implements Student {

    @Value("Masha")
    private String name;

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getKnowledge() {
        return "Python";
    }
}