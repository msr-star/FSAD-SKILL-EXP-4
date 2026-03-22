package com.demo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainXML {

    public static void main(String[] args) {

        // Load Spring IoC container using XML config
        ApplicationContext context =
                new ClassPathXmlApplicationContext("applicationContext.xml");

        System.out.println("==========================================");
        System.out.println("  Spring DI Demo - XML Configuration");
        System.out.println("==========================================");

        // Constructor Injection bean
        Student s1 = (Student) context.getBean("studentConstructor");
        System.out.println("\n-- Constructor Injection --");
        System.out.println(s1);

        // Setter Injection bean
        Student s2 = (Student) context.getBean("studentSetter");
        System.out.println("\n-- Setter Injection --");
        System.out.println(s2);

        System.out.println("==========================================");

        ((ClassPathXmlApplicationContext) context).close();
    }
}
