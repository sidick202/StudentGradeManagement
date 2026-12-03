package testing;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import studentgrade.GradeManager;
import studentgrade.ResultService;
import studentgrade.Student;

/** Integration test (1 test): GradeManager + ResultService working together. */
public class ResultServiceIntegrationTest {

    @Test
    public void testManagerAndServiceWorkTogether() {
        GradeManager manager = new GradeManager();
        ResultService service = new ResultService(manager);

        manager.addStudent(new Student("S1", "Alice"));
        manager.addStudent(new Student("S2", "Bob"));
        manager.addGrade("S1", 15);
        manager.addGrade("S1", 17);
        manager.addGrade("S2", 6);
        manager.addGrade("S2", 8);

        assertTrue(service.hasPassed("S1"));
        assertEquals("Excellent", service.getMention("S1"));
        assertFalse(service.hasPassed("S2"));
        assertEquals("Fail", service.getMention("S2"));
    }
}
