package view;

import controller.StudentController;
import model.Student;
import util.ValidationException;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

/**
 * View layer: displays the menu, reads user input from the console,
 * and prints results / error messages. Contains no business logic or
 * direct database access - everything goes through the Controller.
 */
public class StudentView {

    private final Scanner scanner = new Scanner(System.in);
    private final StudentController controller = new StudentController();

    public void start() {
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt("Enter Choice: ");

            switch (choice) {
                case 1 -> handleAddStudent();
                case 2 -> handleViewAllStudents();
                case 3 -> handleSearchStudent();
                case 4 -> handleUpdateStudent();
                case 5 -> handleDeleteStudent();
                case 6 -> handleSortByMarks();
                case 7 -> handleShowTopper();
                case 8 -> {
                    running = false;
                    System.out.println("Exiting application. Goodbye!");
                }
                default -> System.out.println("Invalid choice. Please select between 1 and 8.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private void printMenu() {
        System.out.println("===== STUDENT MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Search Student");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Sort Students by Marks");
        System.out.println("7. Display Topper");
        System.out.println("8. Exit");
    }

    // ---------- Menu handlers ----------

    private void handleAddStudent() {
        try {
            int id = readInt("Enter Student ID: ");
            String name = readString("Enter Student Name: ");
            String email = readString("Enter Email: ");
            String course = readString("Enter Course: ");
            double marks = readDouble("Enter Marks: ");

            controller.addStudent(id, name, email, course, marks);
            System.out.println("Student added successfully.");
        } catch (ValidationException ve) {
            System.out.println("Validation Error: " + ve.getMessage());
        } catch (SQLException se) {
            System.out.println("Database Error: " + se.getMessage());
        }
    }

    private void handleViewAllStudents() {
        try {
            List<Student> students = controller.viewAllStudents();
            printStudentList(students);
        } catch (SQLException se) {
            System.out.println("Database Error: " + se.getMessage());
        }
    }

    private void handleSearchStudent() {
        try {
            int id = readInt("Enter Student ID to search: ");
            Student student = controller.searchStudent(id);
            if (student == null) {
                System.out.println("No student found with ID " + id + ".");
            } else {
                System.out.println(student);
            }
        } catch (SQLException se) {
            System.out.println("Database Error: " + se.getMessage());
        }
    }

    private void handleUpdateStudent() {
        try {
            int id = readInt("Enter Student ID to update: ");
            String name = readString("Enter new Name: ");
            String email = readString("Enter new Email: ");
            String course = readString("Enter new Course: ");
            double marks = readDouble("Enter new Marks: ");

            boolean updated = controller.updateStudent(id, name, email, course, marks);
            System.out.println(updated ? "Student updated successfully." : "Update failed.");
        } catch (ValidationException ve) {
            System.out.println("Validation Error: " + ve.getMessage());
        } catch (SQLException se) {
            System.out.println("Database Error: " + se.getMessage());
        }
    }

    private void handleDeleteStudent() {
        try {
            int id = readInt("Enter Student ID to delete: ");
            boolean deleted = controller.deleteStudent(id);
            System.out.println(deleted ? "Student deleted successfully." : "Delete failed.");
        } catch (ValidationException ve) {
            System.out.println("Validation Error: " + ve.getMessage());
        } catch (SQLException se) {
            System.out.println("Database Error: " + se.getMessage());
        }
    }

    private void handleSortByMarks() {
        try {
            List<Student> students = controller.getStudentsSortedByMarks();
            System.out.println("-- Students sorted by marks (highest first) --");
            printStudentList(students);
        } catch (SQLException se) {
            System.out.println("Database Error: " + se.getMessage());
        }
    }

    private void handleShowTopper() {
        try {
            Student topper = controller.getTopperStudent();
            if (topper == null) {
                System.out.println("No students found.");
            } else {
                System.out.println("-- Topper Student --");
                System.out.println(topper);
            }
        } catch (SQLException se) {
            System.out.println("Database Error: " + se.getMessage());
        }
    }

    private void printStudentList(List<Student> students) {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // ---------- Input helpers (handle invalid/non-numeric input gracefully) ----------

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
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
                System.out.println("Please enter a valid number.");
            }
        }
    }

    private String readString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}
