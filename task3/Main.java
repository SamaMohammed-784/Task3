package task3;

public class Main {
    public static void main(String[] args) {

        Course c1 = new Course("Math", 3, 1);
        Course c2 = new Course("Programming", 4, 2);

        GeneralProgramStudent s1 = new GeneralProgramStudent("Sama", "1234", 1);

        System.out.println("Register Math: " + s1.registerCourse(c1)); // true
        System.out.println("Register Programming: " + s1.registerCourse(c2)); // true

        s1.grades[0] = 95;
        s1.grades[1] = 80;

        System.out.println("\nRegistered Courses:");
        s1.printRegisteredCourses();
        System.out.println("\nTotal GPA: " + s1.getTotalGPA());
        System.out.println("Expenses: " + s1.calculateExpenses() + " EGP");
    }

}



