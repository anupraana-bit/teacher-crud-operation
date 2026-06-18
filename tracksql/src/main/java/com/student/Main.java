package com.student;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        StudentDao dao     = new StudentDao();
        Scanner    scanner = new Scanner(System.in);

        System.out.println("===========================================");
        System.out.println("   Student Management System (Maven)");
        System.out.println("===========================================");

        boolean running = true;
        while (running) {
            printMenu();
            System.out.print("Enter your choice: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.println("\n--- Add New Student ---");
                    System.out.print("Full Name    : "); String name  = scanner.nextLine();
                    System.out.print("Email        : "); String email = scanner.nextLine();
                    System.out.print("Address      : "); String addr  = scanner.nextLine();
                    System.out.print("Phone Number : "); String phone = scanner.nextLine();
                    dao.addStudent(new Student(name, email, addr, phone));
                    break;

                case "2":
                    System.out.println("\n--- Fetch Student by ID ---");
                    System.out.print("Enter ID: ");
                    try { dao.getStudentById(Integer.parseInt(scanner.nextLine().trim())); }
                    catch (NumberFormatException e) { System.out.println("Invalid ID."); }
                    break;

                case "3":
                    System.out.println("\n--- Update Student ---");
                    System.out.print("Enter ID to update: ");
                    try {
                        int uid = Integer.parseInt(scanner.nextLine().trim());
                        System.out.print("New Full Name    : "); String un = scanner.nextLine();
                        System.out.print("New Email        : "); String ue = scanner.nextLine();
                        System.out.print("New Address      : "); String ua = scanner.nextLine();
                        System.out.print("New Phone Number : "); String up = scanner.nextLine();
                        dao.updateStudent(uid, new Student(un, ue, ua, up));
                    } catch (NumberFormatException e) { System.out.println("Invalid ID."); }
                    break;

                case "4":
                    System.out.println("\n--- Delete Student ---");
                    System.out.print("Enter ID to delete: ");
                    try { dao.deleteStudent(Integer.parseInt(scanner.nextLine().trim())); }
                    catch (NumberFormatException e) { System.out.println("Invalid ID."); }
                    break;

                case "5":
                    System.out.println("\n--- Inserting Sample Data ---");
                    dao.addStudent(new Student("Ram Sharma",  "ram@gmail.com",  "Kathmandu", "9800000001"));
                    dao.addStudent(new Student("Sita Thapa",  "sita@gmail.com", "Pokhara",   "9800000002"));
                    dao.addStudent(new Student("Hari Basnet", "hari@gmail.com", "Lalitpur",  "9800000003"));
                    break;

                case "0":
                    running = false;
                    System.out.println("\nGoodbye!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
            System.out.println();
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("-------------------------------------------");
        System.out.println("  1. Add Student");
        System.out.println("  2. Get Student by ID");
        System.out.println("  3. Update Student (Bonus)");
        System.out.println("  4. Delete Student");
        System.out.println("  5. Insert Sample Data");
        System.out.println("  0. Exit");
        System.out.println("-------------------------------------------");
    }
}