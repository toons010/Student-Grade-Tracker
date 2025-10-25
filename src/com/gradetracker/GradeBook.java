package com.gradetracker;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class GradeBook {
    private List<Student> students = new ArrayList<>();

    public void addStudent(Student s) {
        students.add(s);
        System.out.println("✅ Student added: " + s.getName());
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students yet.");
            return;
        }
        for (Student s : students) {
            System.out.println(s);
        }
    }

    public void viewTopper() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }
        Student topper = students.stream()
                .max(Comparator.comparingDouble(Student::getAverage))
                .orElse(null);
        System.out.println("🏆 Topper: " + topper);
    }

    public void viewClassAverage() {
        if (students.isEmpty()) {
            System.out.println("No students to calculate average.");
            return;
        }
        double avg = students.stream()
                .mapToDouble(Student::getAverage)
                .average()
                .orElse(0);
        System.out.println("📊 Class Average: " + String.format("%.2f", avg));
    }

    // ✅ Add this getter so Menu.java can access the list
    public List<Student> getStudents() {
        return students;
    }
}

