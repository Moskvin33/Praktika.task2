package task2;

public class JavaStudent implements Student {
    private String name;

    // ДОБАВЛЯЕМ конструктор с параметром
    public JavaStudent(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getKnowledge() {
        return "Java";
    }
}