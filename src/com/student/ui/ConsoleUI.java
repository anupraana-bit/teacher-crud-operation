package com.student.ui;

import com.student.model.Student;
import com.student.service.StudentService;
import java.util.List;
import java.util.Scanner;

/**
 * ConsoleUI — manages all console input/output and the application menu loop.
 *
 * SRP: One responsibility — user interaction. No business logic lives here.
 */
public class ConsoleUI {

    private final StudentService service;
    private final Scanner scanner;

    private static final String DIVIDER =
        "+------+----------------------+-----+----------------------+-------+";
    private static final String HEADER =
        "| ID   | Name                 | Age | Course               | GPA   |";

    public ConsoleUI(StudentService service) {
        this.service = service;
        this.scanner = new Scanner(System.in);
    }

    // ──────────────────────────── Main Loop ────────────────────────────

    public void start() {
        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║    STUDENT MANAGEMENT SYSTEM  v1.0     ║");
        System.out.println("╚════════════════════════════════════════╝");

        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1: addStudent();         break;
                case 2: viewAllStudents();    break;
                case 3: searchStudentById();  break;
                case 4: updateStudent();      break;
                case 5: deleteStudent();      break;
                case 6:
                    System.out.println("\n  Goodbye! Exiting Student Management System.");
                    running = false;
                    break;
                default:
                    System.out.println("\n  Invalid choice. Please enter 1-6.");
            }
        }
        scanner.close();
    }

    // ──────────────────────────── Menu ────────────────────────────

    private void printMenu() {
        System.out.println("\n┌────────────────────────────────────┐");
        System.out.println("│           MAIN MENU                │");
        System.out.println("├────────────────────────────────────┤");
        System.out.println("│  1. Add Student                    │");
        System.out.println("│  2. View All Students              │");
        System.out.println("│  3. Search Student By ID           │");
        System.out.println("│  4. Update Student                 │");
        System.out.println("│  5. Delete Student                 │");
        System.out.println("│  6. Exit                           │");
        System.out.println("└────────────────────────────────────┘");
    }

    // ──────────────────────────── Feature Handlers ────────────────────────────

    private void addStudent() {
        System.out.println("\n─── Add New Student ─────────────────────");
        try {
            String name   = readString("  Name   : ");
            int    age    = readInt(   "  Age    : ");
            String course = readString("  Course : ");
            double gpa    = readDouble("  GPA    : ");
            service.addStudent(name, age, course, gpa);
        } catch (IllegalArgumentException e) {
            System.out.println("  ✘  Validation error: " + e.getMessage());
        }
    }

    private void viewAllStudents() {
        System.out.println("\n─── All Students ────────────────────────");
        List<Student> list = service.getAllStudents();
        if (list.isEmpty()) {
            System.out.println("  (No students found.)");
        } else {
            printTableHeader();
            list.forEach(s -> System.out.println(s.toString()));
            System.out.println(DIVIDER);
            System.out.println("  Total: " + list.size() + " student(s).");
        }
    }

    private void searchStudentById() {
        System.out.println("\n─── Search Student By ID ────────────────");
        int id = readInt("  Enter Student ID: ");
        Student s = service.searchById(id);
        if (s != null) {
            printTableHeader();
            System.out.println(s.toString());
            System.out.println(DIVIDER);
        } else {
            System.out.println("  ✘  No student found with ID " + id + ".");
        }
    }

    private void updateStudent() {
        System.out.println("\n─── Update Student ──────────────────────");
        int id = readInt("  Enter Student ID to update: ");
        Student existing = service.searchById(id);
        if (existing == null) {
            System.out.println("  ✘  No student found with ID " + id + ".");
            return;
        }
        System.out.println("  Current record:");
        printTableHeader();
        System.out.println(existing.toString());
        System.out.println(DIVIDER);
        System.out.println("  Enter new values (press Enter to keep current):");
        try {
            String name   = readStringOptional("  Name   [" + existing.getName()   + "]: ", existing.getName());
            String ageStr = readStringOptional("  Age    [" + existing.getAge()    + "]: ", String.valueOf(existing.getAge()));
            String course = readStringOptional("  Course [" + existing.getCourse() + "]: ", existing.getCourse());
            String gpaStr = readStringOptional("  GPA    [" + existing.getGpa()    + "]: ", String.valueOf(existing.getGpa()));

            int    age = Integer.parseInt(ageStr);
            double gpa = Double.parseDouble(gpaStr);
            service.updateStudent(id, name, age, course, gpa);
        } catch (NumberFormatException e) {
            System.out.println("  ✘  Invalid number format.");
        } catch (IllegalArgumentException e) {
            System.out.println("  ✘  Validation error: " + e.getMessage());
        }
    }

    private void deleteStudent() {
        System.out.println("\n─── Delete Student ──────────────────────");
        int id = readInt("  Enter Student ID to delete: ");
        Student existing = service.searchById(id);
        if (existing == null) {
            System.out.println("  ✘  No student found with ID " + id + ".");
            return;
        }
        System.out.println("  Record to delete:");
        printTableHeader();
        System.out.println(existing.toString());
        System.out.println(DIVIDER);
        String confirm = readString("  Confirm delete? (yes/no): ");
        if (confirm.equalsIgnoreCase("yes") || confirm.equalsIgnoreCase("y")) {
            service.deleteStudent(id);
        } else {
            System.out.println("  Delete cancelled.");
        }
    }

    // ──────────────────────────── Helpers ────────────────────────────

    private void printTableHeader() {
        System.out.println(DIVIDER);
        System.out.println(HEADER);
        System.out.println(DIVIDER);
    }

    private String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private String readStringOptional(String prompt, String defaultValue) {
        System.out.print(prompt);
        String input = scanner.nextLine().trim();
        return input.isEmpty() ? defaultValue : input;
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("  ✘  Please enter a valid integer.");
            }
        }
    }

    private double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("  ✘  Please enter a valid decimal number.");
            }
        }
    }
}
