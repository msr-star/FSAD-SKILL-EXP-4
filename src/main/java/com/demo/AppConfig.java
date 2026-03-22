package com.demo;

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@ComponentScan(basePackages = "com.demo")
public class AppConfig {
    // Spring scans "com.demo" and registers all @Component classes
}
