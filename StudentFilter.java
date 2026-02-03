@FunctionalInterface
public interface StudentFilter {
    boolean filter(Student s);
}
public class DuplicateStudentException extends Exception {
    public DuplicateStudentException(String msg) { super(msg); }
}
public class StudentNotFoundException extends Exception {
    public StudentNotFoundException(String msg) { super(msg); }
}
public class CourseNotFoundException extends Exception {
    public CourseNotFoundException(String msg) { super(msg); }
}
public class InvalidScoreException extends Exception {
    public InvalidScoreException(String msg) { super(msg); }
}
