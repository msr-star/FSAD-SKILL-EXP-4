package com.demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainAnnotation {

    public static void main(String[] args) {

        // Load Spring IoC container using Java-based config
        ApplicationContext context =
                new AnnotationConfigApplicationContext(AppConfig.class);

        System.out.println("==========================================");
        System.out.println(" Spring DI Demo - Annotation Configuration");
        System.out.println("==========================================");

        StudentAnnotation student = context.getBean(StudentAnnotation.class);
        System.out.println("\n-- Constructor + Setter Injection --");
        System.out.println(student);

        System.out.println("==========================================");

        ((AnnotationConfigApplicationContext) context).close();
    }
}
