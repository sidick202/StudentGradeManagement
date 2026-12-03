package studentgrade;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Represents a student with a list of grades out of 20.
 */
public class Student {

    private final String id;
    private final String name;
    private final List<Double> grades = new ArrayList<>();

    public Student(String id, String name) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Student ID is required");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Student name is required");
        }
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public List<Double> getGrades() {
        return Collections.unmodifiableList(grades);
    }

    /** Adds a grade between 0 and 20. */
    public void addGrade(double grade) {
        if (grade < 0 || grade > 20) {
            throw new IllegalArgumentException("Grade must be between 0 and 20");
        }
        grades.add(grade);
    }

    /** Average of the grades (0 if there are none). */
    public double getAverage() {
        if (grades.isEmpty()) {
            return 0.0;
        }
        double sum = 0;
        for (double g : grades) {
            sum += g;
        }
        return sum / grades.size();
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - average: %.2f", name, id, getAverage());
    }
}
