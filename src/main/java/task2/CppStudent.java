package task2;

public class CppStudent implements Student {
    private String name;

    public CppStudent(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getKnowledge() {
        return "C++";
    }
}