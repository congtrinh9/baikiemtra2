public class FullTimeStudent extends Student {
    private static final double PRICE_PER_CREDIT = 300;

    public FullTimeStudent(String id, String name, String email) {
        super(id, name, email);
    }

    @Override
    public String getRole() {
        return "FULL_TIME";
    }

    @Override
    public double calculateTuitionFee() {
        return enrolledCourses.stream()
                .mapToInt(Course::getCredits)
                .sum() * PRICE_PER_CREDIT;
    }
}
