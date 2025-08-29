package task4;

public class SummerCourse extends Course {
    public SummerCourse(String name, int level, int creditHours) {
        super(name, creditHours, level, name + "_S" + level);
    }
}
