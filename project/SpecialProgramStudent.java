package project;


public class SpecialProgramStudent extends Student {

    public SpecialProgramStudent(String name, String id, int level) {
        super(name, id, level);
    }

    @Override
    public float calculateExpenses() {
        int totalCredits = 0;
        for (int i = 0; i < noOfCourses; i++) {
            totalCredits += courseList[i].getCreditHours();
        }
        return totalCredits * 500;
    }
}

