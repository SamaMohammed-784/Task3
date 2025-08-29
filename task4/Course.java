package task4;

public class Course {
    private String courseName;
    private int creditHours;
    private int minStudentLevel;
    private String code;

    public Course(String courseName, int creditHours, int minStudentLevel, String code) {
        this.courseName = courseName;
        this.creditHours = creditHours;
        this.minStudentLevel = minStudentLevel;
        this.code = code;
    }

    public String getCourseName() { return courseName; }
    public int getCreditHours() { return creditHours; }
    public int getMinStudentLevel() { return minStudentLevel; }
    public String getCode() { return code; }

    public void printCourseInfo() {
        System.out.println("Course: " + courseName + ", Code: " + code +
                ", Credit Hours: " + creditHours + ", Min Level: " + minStudentLevel);
    }
}
