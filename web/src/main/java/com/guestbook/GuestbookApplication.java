package com.guestbook;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * Main Spring Boot Application - Lab 7: FreeMarker + Email
 * 
 * Lab 7 Features:
 * - FreeMarker template engine for server-side rendering
 * - Email templates with FreeMarker
 * - Gmail SMTP integration
 * - HTML email generation
 * - Automatic email notifications on new book creation
 */
@SpringBootApplication
@ComponentScan(basePackages = {
    "com.guestbook.core",
    "com.guestbook.persistence",
    "com.guestbook"
})
public class GuestbookApplication {
    public static void main(String[] args) {
        SpringApplication.run(GuestbookApplication.class, args);
    }
}
