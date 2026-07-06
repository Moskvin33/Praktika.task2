package task2;

public class PythonStudent implements Student {
    private String name;

    public PythonStudent(String name) {
        this.name = name;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getKnowledge() {
        return "Python";
    }
}