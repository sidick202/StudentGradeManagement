package studentgrade;

import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Manages the collection of students and their grades.
 */
public class GradeManager {

    private final Map<String, Student> students = new LinkedHashMap<>();

    /** Adds a student; duplicate IDs are rejected. */
    public void addStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (students.containsKey(student.getId())) {
            throw new IllegalArgumentException("ID already in use: " + student.getId());
        }
        students.put(student.getId(), student);
    }

    public Optional<Student> findStudent(String id) {
        return Optional.ofNullable(students.get(id));
    }

    public Collection<Student> getAllStudents() {
        return List.copyOf(students.values());
    }

    /** Adds a grade to an existing student. */
    public void addGrade(String studentId, double grade) {
        Student s = findStudent(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + studentId));
        s.addGrade(grade);
    }

    public double getAverage(String studentId) {
        return findStudent(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found: " + studentId))
                .getAverage();
    }

    /** Overall class average (0 if there are no students). */
    public double getClassAverage() {
        if (students.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (Student s : students.values()) {
            sum += s.getAverage();
        }
        return sum / students.size();
    }

    /** Ranking by descending average. */
    public List<Student> getRanking() {
        List<Student> list = new ArrayList<>(students.values());
        list.sort((a, b) -> Double.compare(b.getAverage(), a.getAverage()));
        return list;
    }
}
