package task4;

public abstract class Student {
    protected String name;
    protected String ID;
    protected int level;
    protected double[] grades = new double[6];
    protected Course[] courseList = new Course[6];
    protected int noOfCourses = 0;

    public Student(String name, String ID, int level) {
        this.name = name;
        this.ID = ID;
        this.level = level;
    }

    public abstract float calculateExpenses();

    public boolean registerCourse(Course c) {
        if (noOfCourses < 6) {
            courseList[noOfCourses] = c;
            grades[noOfCourses] = 0.0;
            noOfCourses++;
            return true;
        }
        return false;
    }

    public double getCourseGPA(double grade) {
        if (grade >= 90) return 4.0;
        else if (grade >= 85) return 3.7;
        else if (grade >= 80) return 3.3;
        else if (grade >= 75) return 3.0;
        else if (grade >= 70) return 2.7;
        else if (grade >= 65) return 2.3;
        else if (grade >= 60) return 2.0;
        else if (grade >= 50) return 1.0;
        else return 0.0;
    }

    public double getTotalGPA() {
        double totalPoints = 0;
        int totalCredits = 0;
        for (int i = 0; i < noOfCourses; i++) {
            totalPoints += getCourseGPA(grades[i]) * courseList[i].getCreditHours();
            totalCredits += courseList[i].getCreditHours();
        }
        return (totalCredits == 0) ? 0 : totalPoints / totalCredits;
    }

    public String getName() { return name; }
    public String getID() { return ID; }
    public int getLevel() { return level; }
    public int getNoOfCourses() { return noOfCourses; }
    public Course[] getCourseList() { return courseList; }
    public double[] getGrades() { return grades; }
}
