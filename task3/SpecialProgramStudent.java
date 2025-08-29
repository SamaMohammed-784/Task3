package task3;

public class SpecialProgramStudent extends Student {

    public SpecialProgramStudent(String name, String id, int level) {
        super(name, id, level);
    }

    @Override
    public float calculateExpenses() {
        int totalHours = 0;
        for (int i = 0; i < noOfCourses; i++) {
            totalHours += courseList[i].getCreditHours();
        }
        return totalHours * 500.0f;
    }
}

