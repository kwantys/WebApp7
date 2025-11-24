package com.guestbook.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.view.freemarker.FreeMarkerConfigurer;

/**
 * Конфігурація FreeMarker для веб-шаблонів
 */
@Configuration
public class FreeMarkerWebConfig {

    @Bean
    public FreeMarkerConfigurer freemarkerConfig() {
        FreeMarkerConfigurer configurer = new FreeMarkerConfigurer();
        configurer.setTemplateLoaderPath("classpath:/templates/");
        configurer.setDefaultEncoding("UTF-8");
        
        // Налаштування для підтримки Java 8 Date/Time
        java.util.Properties settings = new java.util.Properties();
        settings.setProperty("datetime_format", "iso");
        settings.setProperty("date_format", "iso");
        settings.setProperty("time_format", "iso");
        settings.setProperty("api_builtin_enabled", "true");
        
        configurer.setFreemarkerSettings(settings);
        
        return configurer;
    }
}
