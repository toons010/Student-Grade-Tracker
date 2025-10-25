package com.gradetracker;

import java.util.HashMap;
import java.util.Map;

public class Student {
    private String name;
    private Map<String, Integer> subjects = new HashMap<>();

    public Student(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void addMark(String subject, int mark) {
        subjects.put(subject, mark);
    }

    public double getAverage() {
        if (subjects.isEmpty()) return 0;
        int total = subjects.values().stream().mapToInt(Integer::intValue).sum();
        return (double) total / subjects.size();
    }

    public String getGrade() {
        double avg = getAverage();
        if (avg >= 90) return "A+";
        if (avg >= 80) return "A";
        if (avg >= 70) return "B";
        if (avg >= 60) return "C";
        if (avg >= 50) return "D";
        return "F";
    }

    @Override
    public String toString() {
        return name + " | Average: " + String.format("%.2f", getAverage()) + " | Grade: " + getGrade();
    }
}

