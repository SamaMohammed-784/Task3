package task3;

public class GeneralProgramStudent extends Student {

    public GeneralProgramStudent(String name, String id, int level) {
        super(name, id, level);
    }

    @Override
    public boolean registerCourse(Course c) {
        if (level >= c.getMinStudentLevel()) {
            return super.registerCourse(c);
        } else {
            System.out.println("Cannot register in this course, required level: " + c.getMinStudentLevel());
            return false;
        }
    }

    @Override
    public float calculateExpenses() {
        return level * 1000.0f;
    }
}
