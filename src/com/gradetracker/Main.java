package com.gradetracker;

public class Main {
    public static void main(String[] args) {
        GradeBook gradeBook = new GradeBook();
        Menu menu = new Menu(gradeBook);
        menu.show();
    }
}

