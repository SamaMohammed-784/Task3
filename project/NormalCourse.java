package project;

public class NormalCourse extends Course {
    public NormalCourse(String name, int minLevel, int creditHours) {
        super(name, minLevel, creditHours);
        this.code = name + "_N" + minLevel;
    }
}
