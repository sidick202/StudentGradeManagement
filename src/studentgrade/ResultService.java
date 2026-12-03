package studentgrade;

/**
 * Service that interprets averages: honors and pass/fail decision.
 */
public class ResultService {

    private static final double PASS_MARK = 10.0;

    private final GradeManager manager;

    public ResultService(GradeManager manager) {
        if (manager == null) {
            throw new IllegalArgumentException("GradeManager is required");
        }
        this.manager = manager;
    }

    /** A student passes if the average is at least 10. */
    public boolean hasPassed(String studentId) {
        return manager.getAverage(studentId) >= PASS_MARK;
    }

    /** Honors level based on the average. */
    public String getMention(String studentId) {
        double avg = manager.getAverage(studentId);
        if (avg >= 16) {
            return "Excellent";
        } else if (avg >= 14) {
            return "Very good";
        } else if (avg >= 12) {
            return "Good";
        } else if (avg >= PASS_MARK) {
            return "Satisfactory";
        }
        return "Fail";
    }

    /** Human-readable summary of a student's result. */
    public String getReport(String studentId) {
        Student s = manager.findStudent(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + studentId));
        return String.format("%s: %.2f/20 - %s (%s)",
                s.getName(), s.getAverage(), getMention(studentId),
                hasPassed(studentId) ? "Passed" : "Not passed");
    }
}
