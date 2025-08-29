package task3;

public abstract class Student {
    protected String name;
    protected String id;
    protected int level;  // 1 → 4
    protected double[] grades;
    protected Course[] courseList;
    protected int noOfCourses;

    public Student(String name, String id, int level) {
        this.name = name;
        this.id = id;
        this.level = level;
        this.grades = new double[6];
        this.courseList = new Course[6];
        this.noOfCourses = 0;
    }

    public abstract float calculateExpenses();

    public boolean registerCourse(Course c) {
        if (noOfCourses >= 6) {
            System.out.println(" Cannot register more than 6 courses!");
            return false;
        }
        courseList[noOfCourses] = c;
        grades[noOfCourses] = 0.0; // default grade
        noOfCourses++;
        return true;
    }

    public void printRegisteredCourses() {
        if (noOfCourses == 0) {
            System.out.println("No courses registered.");
            return;
        }
        for (int i = 0; i < noOfCourses; i++) {
            System.out.print("Course " + (i+1) + ": ");
            courseList[i].printInfo();
            System.out.println("   Grade: " + grades[i]);
        }
    }

    // GPA calculation based on grade * credit hours
    public double getTotalGPA() {
        double weightedSum = 0;
        int totalHours = 0;
        for (int i = 0; i < noOfCourses; i++) {
            weightedSum += getCourseGPA(grades[i]) * courseList[i].getCreditHours();
            totalHours += courseList[i].getCreditHours();
        }
        return (totalHours == 0) ? 0 : weightedSum / totalHours;
    }

    // Convert percentage grade to GPA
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
}
