package studentgrade;

import java.util.Scanner;

/**
 * Console application for grade management.
 */
public class Main {

    public static void main(String[] args) {
        GradeManager manager = new GradeManager();
        ResultService service = new ResultService(manager);
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n=== Student Grade Management ===");
            System.out.println("1. Add a student");
            System.out.println("2. Add a grade");
            System.out.println("3. Show a student's result");
            System.out.println("4. Show ranking");
            System.out.println("5. Class average");
            System.out.println("0. Quit");
            System.out.print("Choice: ");

            if (!scanner.hasNextLine()) {
                break;
            }
            String choice = scanner.nextLine().trim();

            try {
                switch (choice) {
                    case "1" -> {
                        System.out.print("ID: ");
                        String id = scanner.nextLine().trim();
                        System.out.print("Name: ");
                        String name = scanner.nextLine().trim();
                        manager.addStudent(new Student(id, name));
                        System.out.println("Student added.");
                    }
                    case "2" -> {
                        System.out.print("ID: ");
                        String id = scanner.nextLine().trim();
                        System.out.print("Grade (0-20): ");
                        double grade = Double.parseDouble(scanner.nextLine().trim().replace(',', '.'));
                        manager.addGrade(id, grade);
                        System.out.println("Grade added.");
                    }
                    case "3" -> {
                        System.out.print("ID: ");
                        System.out.println(service.getReport(scanner.nextLine().trim()));
                    }
                    case "4" -> {
                        int rank = 1;
                        for (Student s : manager.getRanking()) {
                            System.out.println(rank++ + ". " + s);
                        }
                    }
                    case "5" -> System.out.printf("Class average: %.2f%n", manager.getClassAverage());
                    case "0" -> running = false;
                    default -> System.out.println("Invalid choice.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: invalid grade.");
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        System.out.println("Goodbye!");
    }
}
