package testing;

import static org.junit.Assert.assertTrue;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

import org.junit.Test;
import studentgrade.Main;

/** System test (1 test): the whole application driven through the console. */
public class StudentSystemTest {

    @Test
    public void testFullConsoleSession() throws Exception {
        String input = String.join("\n",
                "1", "S1", "Alice",   // add a student
                "2", "S1", "14",      // add a grade
                "3", "S1",            // show the result
                "0") + "\n";          // quit

        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;
        ByteArrayOutputStream output = new ByteArrayOutputStream();

        try {
            System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));
            System.setOut(new PrintStream(output, true, "UTF-8"));

            Main.main(new String[0]);
        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }

        String console = output.toString("UTF-8");
        assertTrue(console.contains("Student added."));
        assertTrue(console.contains("Grade added."));
        assertTrue(console.contains("Alice: 14.00/20"));
        assertTrue(console.contains("Very good"));
        assertTrue(console.contains("Passed"));
        assertTrue(console.contains("Goodbye!"));
    }
}
