import java.util.*;

public abstract class Student extends Person {
    protected double gpa;
    protected List<Course> enrolledCourses = new ArrayList<>();

    public Student(String id, String name, String email) {
        super(id, name, email);
    }

    public double getGpa() { return gpa; }

    public void enrollCourse(Course c) {
        if (!enrolledCourses.contains(c))
            enrolledCourses.add(c);
    }

    public void removeCourse(Course c) {
        enrolledCourses.remove(c);
    }

    public double calculateAverageScore(Map<String, Double> scores) {
        if (scores == null || scores.isEmpty()) return 0;
        gpa = scores.values().stream()
                .mapToDouble(Double::doubleValue)
                .average().orElse(0);
        return gpa;
    }

    public abstract double calculateTuitionFee();
}
