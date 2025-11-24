package com.guestbook.service;

import com.guestbook.core.domain.Book;
import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.Map;

/**
 * Сервіс для надсилання email повідомлень через Gmail SMTP
 * 
 * Lab 7 Features:
 * - HTML email generation through FreeMarker
 * - Gmail SMTP integration
 * - Automatic notifications on new book creation
 * - Styled email templates with logo and conditional content
 */
@Service
public class MailService {
    private static final Logger logger = LoggerFactory.getLogger(MailService.class);
    
    private final JavaMailSender mailSender;
    private final EmailTemplateProcessor templateProcessor;
    
    @Value("${mail.recipient:your-email@gmail.com}")
    private String recipient;
    
    @Value("${mail.from:bookapp@erlkonig.sumdu.edu.ua}")
    private String from;

    public MailService(JavaMailSender mailSender, 
                      EmailTemplateProcessor templateProcessor) {
        this.mailSender = mailSender;
        this.templateProcessor = templateProcessor;
        logger.info("MailService initialized");
    }

    /**
     * Надсилання email про нову книгу
     * 
     * @param book об'єкт книги для відправки
     */
    public void sendNewBookEmail(Book book) {
        logger.info("=== Starting email send process ===");
        logger.info("Book: '{}'", book.getTitle());
        logger.info("Recipient: {}", recipient);
        logger.info("From: {}", from);
        
        try {
            // Формування моделі даних для шаблону
            Map<String, Object> model = new HashMap<>();
            model.put("title", book.getTitle());
            model.put("author", book.getAuthor());
            model.put("year", book.getPubYear() != null ? book.getPubYear() : 0);
            
            // Форматування дати
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");
            model.put("added", LocalDateTime.now().format(formatter));
            
            logger.info("Model prepared: {}", model);
            
            // Генерація HTML через FreeMarker
            String html = templateProcessor.process("new_book.ftl", model);
            logger.info("✓ HTML generated successfully, length: {}", html.length());
            
            // Створення email повідомлення
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(
                    message, 
                    MimeMessageHelper.MULTIPART_MODE_MIXED_RELATED,
                    "UTF-8"
            );
            
            helper.setTo(recipient);
            helper.setSubject("📚 Нова книга в каталозі: " + book.getTitle());
            helper.setText(html, true); // true = HTML content
            helper.setFrom(from);
            
            logger.info("✓ Email message prepared");
            logger.info("  To: {}", recipient);
            logger.info("  Subject: 📚 Нова книга в каталозі: {}", book.getTitle());
            
            // Надсилання email
            logger.info("Attempting to send email via SMTP...");
            mailSender.send(message);
            
            logger.info("=== ✓✓✓ Email sent SUCCESSFULLY to: {} ===", recipient);
            logger.info("Please check your email inbox (and Spam folder)");
            
        } catch (Exception e) {
            logger.error("=== ✗✗✗ Email sending FAILED ===");
            logger.error("Error details: {}", e.getMessage());
            logger.error("Stack trace:", e);
            logger.error("Check your SMTP configuration:");
            logger.error("  - App Password correct?");
            logger.error("  - Internet connection working?");
            logger.error("  - Firewall not blocking port 587?");
            // Не кидаємо виняток, щоб не перервати процес додавання книги
        }
    }
}
