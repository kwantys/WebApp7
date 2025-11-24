package com.guestbook.config;

import freemarker.template.Configuration;
import org.springframework.context.annotation.Bean;

/**
 * Конфігурація FreeMarker для email шаблонів
 * 
 * Окрема конфігурація для email шаблонів, які знаходяться в /mail-templates/
 * Веб-шаблони автоматично налаштовуються Spring Boot через starter
 */
@org.springframework.context.annotation.Configuration
public class EmailFreemarkerConfig {

    /**
     * Bean для обробки email шаблонів з директорії /mail-templates/
     */
    @Bean(name = "emailFreemarkerConfiguration")
    public Configuration freemarkerEmailConfig() {
        Configuration cfg = new Configuration(Configuration.VERSION_2_3_32);
        
        // Завантаження шаблонів з classpath:/mail-templates/
        cfg.setClassLoaderForTemplateLoading(
                getClass().getClassLoader(),
                "/mail-templates/"
        );
        
        cfg.setDefaultEncoding("UTF-8");
        cfg.setLogTemplateExceptions(false);
        cfg.setWrapUncheckedExceptions(true);
        
        // Підтримка Java 8 Date/Time API
        cfg.setAPIBuiltinEnabled(true);
        
        return cfg;
    }
}
