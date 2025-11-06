package com.example.springdi;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Course course() {
        Course c = new Course();
        c.displayCourse(); // optional line to verify creation
        return c;
    }

    @Bean
    public Student student() {
        // Spring will inject Course bean into Student
        return new Student(course());
    }
}
