package com.gradetracker;

import java.util.Scanner;

public class Menu {
    private GradeBook gradeBook;
    private Scanner scanner;

    public Menu(GradeBook gradeBook) {
        this.gradeBook = gradeBook;
        this.scanner = new Scanner(System.in);
    }

    public void show() {
        while (true) {
            System.out.println("\n=== Student Grade Tracker ===");
            System.out.println("1. Add Student");
            System.out.println("2. Add Marks to Student");
            System.out.println("3. View All Students");
            System.out.println("4. View Topper");
            System.out.println("5. View Class Average");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = Utils.safeReadInt(scanner);

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> addMarks();
                case 3 -> gradeBook.viewStudents();
                case 4 -> gradeBook.viewTopper();
                case 5 -> gradeBook.viewClassAverage();
                case 6 -> {
                    System.out.println("👋 Exiting Grade Tracker...");
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void addStudent() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        gradeBook.addStudent(new Student(name));
    }

    private void addMarks() {
        System.out.print("Enter student name: ");
        String name = scanner.nextLine();
        Student target = gradeBook.getStudents().stream()
                .filter(s -> s.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
        if (target == null) {
            System.out.println("❌ Student not found.");
            return;
        }
        System.out.print("Enter subject: ");
        String subject = scanner.nextLine();
        System.out.print("Enter mark (0-100): ");
        int mark = Utils.safeReadInt(scanner);
        target.addMark(subject, mark);
        System.out.println("✅ Mark added successfully.");
    }
}

