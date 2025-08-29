package task4;

public class NormalCourse extends Course {
    public NormalCourse(String name, int level, int creditHours) {
        super(name, creditHours, level, name + "_N" + level);
    }
}
