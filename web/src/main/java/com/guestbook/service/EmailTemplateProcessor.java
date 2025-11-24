package com.guestbook.service;

import freemarker.template.Configuration;
import freemarker.template.Template;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.io.StringWriter;
import java.util.Map;

/**
 * Компонент для обробки FreeMarker шаблонів email повідомлень
 * 
 * Використовує окрему конфігурацію для email шаблонів з /mail-templates/
 */
@Component
public class EmailTemplateProcessor {
    private static final Logger logger = LoggerFactory.getLogger(EmailTemplateProcessor.class);
    
    private final Configuration cfg;

    public EmailTemplateProcessor(@Qualifier("emailFreemarkerConfiguration") Configuration cfg) {
        this.cfg = cfg;
        logger.info("EmailTemplateProcessor initialized with email template configuration");
    }

    /**
     * Обробка FreeMarker шаблону з моделлю даних
     * 
     * @param templateName назва файлу шаблону (наприклад, "new_book.ftl")
     * @param model Map з даними для підстановки в шаблон
     * @return згенерований HTML
     */
    public String process(String templateName, Map<String, Object> model) {
        try {
            logger.debug("Processing template: {}", templateName);
            
            Template template = cfg.getTemplate(templateName);
            StringWriter writer = new StringWriter();
            template.process(model, writer);
            
            String result = writer.toString();
            logger.debug("Template processed successfully, result length: {}", result.length());
            
            return result;
            
        } catch (Exception e) {
            logger.error("Cannot render template: {}", templateName, e);
            throw new RuntimeException("Cannot render template " + templateName, e);
        }
    }
}
