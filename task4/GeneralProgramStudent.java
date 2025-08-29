package task4;

public class GeneralProgramStudent extends Student {
    public GeneralProgramStudent(String name, String ID, int level) {
        super(name, ID, level);
    }

    @Override
    public boolean registerCourse(Course c) {
        if (level >= c.getMinStudentLevel() && noOfCourses < 6) {
            courseList[noOfCourses] = c;
            grades[noOfCourses] = 0.0;
            noOfCourses++;
            return true;
        }
        return false;
    }

    @Override
    public float calculateExpenses() {
        return level * 1000.0f;
    }
}

