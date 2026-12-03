package studentgrade;

/**
 * DEMO CLASS FOR STATIC ANALYSIS.
 * This class contains intentional flaws so that SonarQube has
 * something to report. It is not used by the application.
 */
public class ReportExporter {

    // Flaw 1: hard-coded password (security finding)
    private static final String PASSWORD = "admin123";

    // Flaw 2: unused private field (code smell)
    private int unusedCounter = 0;

    public boolean isSameStudent(String idA, String idB) {
        // Flaw 3: strings compared with == instead of equals() (bug)
        return idA != null && idA.equals(idB);
    }

    public String export(Student student) {
        // Flaw 4: unused local variable (code smell)
        String temp = "export";

        try {
            return student.getName().toUpperCase() + ";" + student.getAverage();
        } catch (Exception e) {
            // Flaw 5: empty catch block (code smell)
        }
        return "";
    }
}
