import java.util.*;
import java.util.stream.Collectors;

public class StudentManagement {

    Repository<Student> students = new Repository<>();
    Repository<Course> courses = new Repository<>();
    Map<String, Map<String, Double>> scoreBoard = new HashMap<>();

    /* ========== 1. INIT SAMPLE DATA ========== */
    public void initSampleData() {
        for (int i = 1; i <= 5; i++)
            students.add("F" + i,
                    new FullTimeStudent("F" + i, "Full " + i, "f" + i + "@mail.com"));

        for (int i = 1; i <= 5; i++)
            students.add("P" + i,
                    new PartTimeStudent("P" + i, "Part " + i, "p" + i + "@mail.com"));

        courses.add("C1", new Course("C1", "Java", 3));
        courses.add("C2", new Course("C2", "Web", 4));
        courses.add("C3", new Course("C3", "SQL", 2));
        courses.add("C4", new Course("C4", "Spring", 3));
        courses.add("C5", new Course("C5", "Android", 4));
    }

    /* ========== 2. ADD STUDENT ========== */
    public void addStudent(Student s) throws DuplicateStudentException {
        if (students.exists(s.getId()))
            throw new DuplicateStudentException("Trùng ID sinh viên");
        students.add(s.getId(), s);
    }

    /* ========== 3. ADD COURSE ========== */
    public void addCourse(Course c) throws DuplicateStudentException {
        if (courses.exists(c.getCourseId()))
            throw new DuplicateStudentException("Trùng ID khóa học");
        courses.add(c.getCourseId(), c);
    }

    /* ========== 4. ENROLL COURSE ========== */
    public void enrollStudentToCourse(String sid, String cid)
            throws StudentNotFoundException, CourseNotFoundException {

        Student s = students.findById(sid)
                .orElseThrow(() -> new StudentNotFoundException("Không tìm thấy sinh viên"));
        Course c = courses.findById(cid)
                .orElseThrow(() -> new CourseNotFoundException("Không tìm thấy khóa học"));

        s.enrollCourse(c);
    }

    /* ========== 5. INPUT SCORE ========== */
    public void inputScore(String sid, String cid, double score)
            throws InvalidScoreException {

        if (score < 0 || score > 10)
            throw new InvalidScoreException("Điểm phải từ 0–10");

        scoreBoard.putIfAbsent(sid, new HashMap<>());
        scoreBoard.get(sid).put(cid, score);

        students.findById(sid)
                .ifPresent(s -> s.calculateAverageScore(scoreBoard.get(sid)));
    }

    /* ========== THREAD SAFE ========== */
    public synchronized void safeInputScore(String sid, String cid, double score)
            throws InvalidScoreException {
        inputScore(sid, cid, score);
    }

    /* ========== 6. PRINT SCOREBOARD ========== */
    public void printStudentScoreBoard(String sid)
            throws StudentNotFoundException {

        Student s = students.findById(sid)
                .orElseThrow(() -> new StudentNotFoundException("Không tìm thấy sinh viên"));

        Map<String, Double> scores = scoreBoard.getOrDefault(sid, new HashMap<>());
        System.out.println("Sinh viên: " + s.getName());

        scores.forEach((cid, sc) ->
                System.out.println("  " + cid + " : " + sc));

        System.out.println("GPA: " + s.getGpa());
    }

    /* ========== 7. SEARCH (OVERLOADING) ========== */
    public Optional<Student> searchStudent(String id) {
        return students.findById(id);
    }

    public List<Student> searchStudent(String name, double minGpa) {
        return students.findAll().stream()
                .filter(s -> s.getName().toLowerCase().contains(name.toLowerCase()))
                .filter(s -> s.getGpa() >= minGpa)
                .collect(Collectors.toList());
    }

    /* ========== 8. FILTER & SORT (LAMBDA) ========== */
    public List<Student> filterStudents(StudentFilter filter) {
        return students.findAll().stream()
                .filter(filter::filter)
                .collect(Collectors.toList());
    }

    public List<Student> sortByGpaDesc() {
        return students.findAll().stream()
                .sorted((a, b) -> Double.compare(b.getGpa(), a.getGpa()))
                .collect(Collectors.toList());
    }

    public List<Student> sortByNameAsc() {
        return students.findAll().stream()
                .sorted(Comparator.comparing(Student::getName))
                .collect(Collectors.toList());
    }

    /* ========== 9. CALCULATE TUITION (POLYMORPHISM) ========== */
    public double calculateTuition(Student s) {
        return s.calculateTuitionFee();
    }

    /* ========== 10. MULTI THREAD INPUT ========== */
    public void autoInputScoreMultiThread() {
        List<String> sids = students.findAll()
                .stream().map(Student::getId).toList();
        List<String> cids = courses.findAll()
                .stream().map(Course::getCourseId).toList();

        Thread t1 = new Thread(new ScoreInputTask(this, sids, cids));
        Thread t2 = new Thread(new ScoreInputTask(this, sids, cids));

        t1.start();
        t2.start();
    }
}
