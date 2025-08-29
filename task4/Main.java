package task4;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Total Number of students: ");
        int numStudents = sc.nextInt(); sc.nextLine();

        Student[] students = new Student[numStudents];

        for (int i = 0; i < numStudents; i++) {
            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter student type (0: general, 1: special): ");
            int type = sc.nextInt(); sc.nextLine();

            System.out.print("Enter name: "); String name = sc.nextLine();
            System.out.print("Enter ID: "); String ID = sc.nextLine();
            System.out.print("Enter student level: "); int level = sc.nextInt(); sc.nextLine();

            Student s = new GeneralProgramStudent(name, ID, level); // مؤقت
            students[i] = s;

            System.out.print("Number of courses to be registered: ");
            int numCourses = sc.nextInt(); sc.nextLine();

            for (int j = 0; j < numCourses; j++) {
                System.out.println("Course " + (j+1) + ":");
                System.out.print("Code: "); String code = sc.nextLine();

                Course c = CourseList.searchCourse(code);
                if (c == null) { System.out.println("Error: Course not found"); j--; continue; }

                boolean registered = s.registerCourse(c);
                if (!registered) { System.out.println("Error: You cannot register in this course"); j--; continue; }

                System.out.print("Grade: "); double grade = sc.nextDouble(); sc.nextLine();
                s.getGrades()[s.getNoOfCourses()-1] = grade;
            }
        }

        for (Student s : students) {
            System.out.println("\nStudent Name: " + s.getName());
            System.out.println("Student ID: " + s.getID());
            System.out.println("Student Level: " + s.getLevel());
            System.out.println("Registered Courses:");
            for (int i = 0; i < s.getNoOfCourses(); i++) {
                Course c = s.getCourseList()[i];
                System.out.println(c.getCourseName() + " - Grade: " + s.getGrades()[i]);
            }
            System.out.println("Expenses: " + s.calculateExpenses() + " EGP");
            System.out.println("Total GPA: " + s.getTotalGPA());
        }

        sc.close();
    }
}
