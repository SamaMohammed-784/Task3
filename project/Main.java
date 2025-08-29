package project;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Total Number of students: ");
        int totalStudents = sc.nextInt();
        sc.nextLine();

        Student[] students = new Student[totalStudents];

        for (int i = 0; i < totalStudents; i++) {
            System.out.println("For each student:  ");
            System.out.print("Enter student type (0: general, 1: special): ");
            int type = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter ID: ");
            String id = sc.nextLine();

            System.out.print("Enter student level: ");
            int level = sc.nextInt();
            sc.nextLine();

            Student s;
            if (type == 0) {
                s = new GeneralProgramStudent(name, id, level);
            } else {
                s = new SpecialProgramStudent(name, id, level);
            }

            System.out.print("Number of courses to be registered: ");
            int nCourses = sc.nextInt();
            sc.nextLine();

            for (int j = 0; j < nCourses; j++) {
                System.out.println("Course " + (j + 1) + ": ");
                System.out.print("Code: ");
                String code = sc.nextLine();

                Course c = CourseList.searchCourse(code);

                if (c != null) {
                    boolean registered = s.registerCourse(c);
                    if (registered) {
                        System.out.print("Grade: ");
                        double grade = sc.nextDouble();
                        sc.nextLine();
                        s.setGrade(j, grade);
                    } else {
                        System.out.println("Error: You cannot register in this course");
                    }
                } else {
                    System.out.println("Error: Course not found");
                }
            }

            students[i] = s;
        }


        for (Student s : students) {
            System.out.println("\n--- Student Info ---");
            System.out.println("studentName: " + s.getName());
            System.out.println("studentID: " + s.getId());
            System.out.println("studentLevel: " + s.getLevel());
            System.out.println("List of registered courses:");
            s.printRegisteredCourses();
            System.out.println("Student expenses: " + s.calculateExpenses() + " EGP");
            System.out.println("student GPA: " + s.getTotalGPA());
        }
    }
}
