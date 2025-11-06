package com.example.springdi;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        // Create Spring container using Java config class
        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        // Retrieve Student bean and use it
        Student student = context.getBean(Student.class);
        student.displayInfo();

        // Close context (optional)
        ((AnnotationConfigApplicationContext) context).close();
    }
}
