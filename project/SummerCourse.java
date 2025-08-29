package project;

public class SummerCourse extends Course {
    public SummerCourse(String name, int minLevel, int creditHours) {
        super(name, minLevel, creditHours);
        this.code = name + "_S" + minLevel;
    }
}

