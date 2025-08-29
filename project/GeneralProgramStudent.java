package project;

public class GeneralProgramStudent extends Student {

    public GeneralProgramStudent(String name, String id, int level) {
        super(name, id, level);
    }

    @Override
    public boolean registerCourse(Course c) {
        if (c.getMinStudentLevel() > this.level) {
            System.out.println("Error: You cannot register in this course");
            return false;
        }
        return super.registerCourse(c);
    }

    @Override
    public float calculateExpenses() {
        return level * 1000;
    }
}
