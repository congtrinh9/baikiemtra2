import java.util.*;

public class ScoreInputTask implements Runnable {
    private StudentManagement sm;
    private List<String> studentIds;
    private List<String> courseIds;

    public ScoreInputTask(StudentManagement sm,
                          List<String> studentIds,
                          List<String> courseIds) {
        this.sm = sm;
        this.studentIds = studentIds;
        this.courseIds = courseIds;
    }

    @Override
    public void run() {
        Random rd = new Random();
        for (String sid : studentIds) {
            for (String cid : courseIds) {
                double score = rd.nextDouble() * 10;
                try {
                    sm.safeInputScore(sid, cid, score);
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }
        }
    }
}
