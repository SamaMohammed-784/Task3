package task3;

public class Course {
    private String name;
    private int creditHours;
    private int minStudentLevel;

    public Course(String name, int creditHours, int minStudentLevel) {
        this.name = name;
        this.creditHours = creditHours;
        this.minStudentLevel = minStudentLevel;
    }

    public String getName() {
        return name;
    }

    public int getCreditHours() {
        return creditHours;
    }

    public int getMinStudentLevel() {
        return minStudentLevel;
    }

    public void printInfo() {
        System.out.println("Course: " + name + ", Credit Hours: " + creditHours + ", Min Level: " + minStudentLevel);
    }
}
