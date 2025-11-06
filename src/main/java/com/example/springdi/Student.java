package com.example.springdi;

public class Student {
    private final Course course;

    // Constructor injection
    public Student(Course course) {
        this.course = course;
    }

    public void displayInfo() {
        System.out.println("Student enrolled in:");
        course.displayCourse();
    }
}
