package com.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class StudentAnnotation {

    // ── Constructor Injection via @Value ──────────────────
    private int    studentId;
    private String name;
    private String course;
    private int    year;

    // Constructor Injection using @Value
    public StudentAnnotation(
            @Value("201")                    int studentId,
            @Value("Priya Sharma")           String name,
            @Value("Cloud Computing")        String course,
            @Value("2")                      int year) {
        this.studentId = studentId;
        this.name      = name;
        this.course    = course;
        this.year      = year;
    }

    // ── Setter Injection via @Value ───────────────────────
    @Value("Cyber Security")   // overrides course via setter
    public void setCourse(String course) { this.course = course; }

    @Value("3")                // overrides year via setter
    public void setYear(int year) { this.year = year; }

    // ── Getters ───────────────────────────────────────────
    public int    getStudentId() { return studentId; }
    public String getName()      { return name;      }
    public String getCourse()    { return course;    }
    public int    getYear()      { return year;      }

    @Override
    public String toString() {
        return "StudentAnnotation {" +
               "\n   studentId = " + studentId +
               "\n   name      = " + name +
               "\n   course    = " + course +
               "\n   year      = " + year +
               "\n}";
    }
}
