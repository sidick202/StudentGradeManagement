package testing;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import studentgrade.GradeManager;
import studentgrade.ResultService;
import studentgrade.Student;

/** Acceptance tests (2 tests): scenarios from the teacher's point of view. */
public class StudentAcceptanceTest {

    @Test
    public void teacherCanSeeWhoPassedTheCourse() {
        GradeManager manager = new GradeManager();
        ResultService service = new ResultService(manager);
        manager.addStudent(new Student("S1", "Alice"));
        manager.addGrade("S1", 11);
        manager.addGrade("S1", 13);

        String report = service.getReport("S1");

        assertTrue(report.contains("Alice"));
        assertTrue(report.contains("12.00/20"));
        assertTrue(report.contains("Good"));
        assertTrue(report.contains("Passed"));
    }

    @Test
    public void teacherCanRankStudentsFromBestToWorst() {
        GradeManager manager = new GradeManager();
        manager.addStudent(new Student("S1", "Alice"));
        manager.addStudent(new Student("S2", "Bob"));
        manager.addStudent(new Student("S3", "Chloe"));
        manager.addGrade("S1", 10);
        manager.addGrade("S2", 18);
        manager.addGrade("S3", 14);

        assertEquals("Bob", manager.getRanking().get(0).getName());
        assertEquals("Chloe", manager.getRanking().get(1).getName());
        assertEquals("Alice", manager.getRanking().get(2).getName());
    }
}
