package project;

public abstract class Student {
    protected String name;
    protected String id;
    protected int level;
    protected double[] grades = new double[6];
    protected Course[] courseList = new Course[6];
    protected int noOfCourses;

    public Student(String name, String id, int level) {
        this.name = name;
        this.id = id;
        this.level = level;
        this.noOfCourses = 0;
    }

    public abstract float calculateExpenses();

    public boolean registerCourse(Course c) {
        if (noOfCourses >= 6) return false;
        courseList[noOfCourses] = c;
        noOfCourses++;
        return true;
    }

    public void setGrade(int index, double grade) {
        if (index >= 0 && index < grades.length) {
            grades[index] = grade;
        }
    }

    public void printRegisteredCourses() {
        System.out.println("Registered Courses for " + name + ":");
        for (int i = 0; i < noOfCourses; i++) {
            System.out.println(courseList[i].toString() + " | Grade: " + grades[i]);
        }
    }

    public double getTotalGPA() {
        double totalPoints = 0, totalCredits = 0;
        for (int i = 0; i < noOfCourses; i++) {
            double gpa = getCourseGPA(grades[i]);
            totalPoints += gpa * courseList[i].getCreditHours();
            totalCredits += courseList[i].getCreditHours();
        }
        return (totalCredits == 0) ? 0 : totalPoints / totalCredits;
    }

    public double getCourseGPA(double grade) {
        if (grade >= 98) return 4.0;
        else if (grade >= 93) return 4.0;
        else if (grade >= 90) return 3.7;
        else if (grade >= 87) return 3.3;
        else if (grade >= 83) return 3.0;
        else if (grade >= 80) return 2.7;
        else if (grade >= 77) return 2.3;
        else if (grade >= 73) return 2.0;
        else if (grade >= 70) return 1.7;
        else if (grade >= 67) return 1.3;
        else if (grade >= 63) return 1.0;
        else if (grade >= 60) return 0.7;
        else return 0.0;
    }

    public String getName() { return name; }
    public String getId() { return id; }
    public int getLevel() { return level; }
}

