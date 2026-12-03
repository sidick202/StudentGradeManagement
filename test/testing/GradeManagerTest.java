package testing;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import org.junit.Test;
import studentgrade.GradeManager;
import studentgrade.Student;

/** Unit tests (2 tests): GradeManager in isolation. */
public class GradeManagerTest {

    @Test
    public void testAverageIsComputedCorrectly() {
        GradeManager manager = new GradeManager();
        manager.addStudent(new Student("S1", "Alice"));
        manager.addGrade("S1", 12);
        manager.addGrade("S1", 16);

        assertEquals(14.0, manager.getAverage("S1"), 0.001);
    }

    @Test
    public void testDuplicateStudentIsRejected() {
        GradeManager manager = new GradeManager();
        manager.addStudent(new Student("S1", "Alice"));

        assertThrows(IllegalArgumentException.class,
                () -> manager.addStudent(new Student("S1", "Bob")));
    }
}
