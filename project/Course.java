package project;

public abstract class Course {
    protected String name;
    protected String code;
    protected int minStudentLevel;
    protected int creditHours;

    public Course() {}

    public Course(String name, int minStudentLevel, int creditHours) {
        this.name = name;
        this.minStudentLevel = minStudentLevel;
        this.creditHours = creditHours;
    }

    public String getCode() { return code; }
    public String getName() { return name; }
    public int getMinStudentLevel() { return minStudentLevel; }
    public int getCreditHours() { return creditHours; }

    @Override
    public String toString() {
        return "Code: " + code + ", Name: " + name + ", Credit Hours: " + creditHours + ", Min Level: " + minStudentLevel;
    }
}

