package com.guestbook.controller;

import com.guestbook.core.domain.Book;
import com.guestbook.core.domain.Comment;
import com.guestbook.core.domain.Page;
import com.guestbook.core.domain.PageRequest;
import com.guestbook.core.service.CatalogService;
import com.guestbook.core.service.CommentService;
import com.guestbook.core.service.NotFoundException;
import com.guestbook.service.MailService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

/**
 * MVC Controller для роботи з книгами через FreeMarker шаблони
 * 
 * Lab 7 Key Features:
 * - FreeMarker templates instead of Thymeleaf
 * - Email notification on book creation
 * - Integration with MailService
 */
@Controller
@RequestMapping("/books")
public class BookController {
    private static final Logger logger = LoggerFactory.getLogger(BookController.class);

    private final CatalogService catalogService;
    private final CommentService commentService;
    private final MailService mailService;

    public BookController(CatalogService catalogService, 
                         CommentService commentService,
                         MailService mailService) {
        this.catalogService = catalogService;
        this.commentService = commentService;
        this.mailService = mailService;
        logger.info("BookController initialized with MailService");
    }

    /**
     * GET /books - Список книг
     */
    @GetMapping
    public String listBooks(
            @RequestParam(required = false) String q,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Model model) {
        
        logger.debug("GET /books - page={}, size={}, query='{}'", page, size, q);

        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Book> booksPage = catalogService.searchBooks(pageRequest, q);

        model.addAttribute("books", booksPage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", booksPage.getTotalPages());
        model.addAttribute("totalElements", booksPage.getTotalElements());
        model.addAttribute("hasNext", booksPage.hasNext());
        model.addAttribute("hasPrevious", booksPage.hasPrevious());
        model.addAttribute("searchQuery", q != null ? q : "");

        logger.info("Rendering books list: {} books on page {}/{}", 
                   booksPage.getContent().size(), page + 1, booksPage.getTotalPages());

        return "books"; // templates/books.ftl
    }

    /**
     * GET /books/add - Форма додавання книги
     */
    @GetMapping("/add")
    public String showAddForm(Model model) {
        logger.debug("GET /books/add - showing add form");
        
        model.addAttribute("book", new Book());
        
        return "book-form"; // templates/book-form.ftl
    }

    /**
     * POST /books/add - Збереження нової книги + надсилання email
     */
    @PostMapping("/add")
    public String addBook(
            @Valid @ModelAttribute("book") Book book,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            Model model) {
        
        logger.debug("POST /books/add - title='{}'", book.getTitle());

        if (bindingResult.hasErrors()) {
            logger.warn("Validation errors: {}", bindingResult.getAllErrors());
            model.addAttribute("book", book);
            return "book-form";
        }

        try {
            Book savedBook = catalogService.addBook(book);
            logger.info("Book added: id={}, title='{}'", savedBook.getId(), savedBook.getTitle());
            
            // LAB 7: Надсилання email про нову книгу
            try {
                mailService.sendNewBookEmail(savedBook);
                logger.info("Email notification sent for book: '{}'", savedBook.getTitle());
            } catch (Exception e) {
                logger.error("Failed to send email notification", e);
                // Продовжуємо роботу навіть якщо email не відправився
            }
            
            redirectAttributes.addFlashAttribute("successMessage", 
                "Книгу '" + savedBook.getTitle() + "' успішно додано! Email повідомлення відправлено.");
            
            return "redirect:/books";
            
        } catch (Exception e) {
            logger.error("Error adding book: {}", e.getMessage());
            model.addAttribute("errorMessage", "Помилка при додаванні книги");
            model.addAttribute("book", book);
            return "book-form";
        }
    }

    /**
     * GET /books/{id} - Деталі книги з коментарями
     */
    @GetMapping("/{id}")
    public String showBookDetails(@PathVariable Long id, Model model) {
        logger.debug("GET /books/{} - showing book details", id);

        Book book = catalogService.getBook(id)
                .orElseThrow(() -> new NotFoundException("Book not found with id: " + id));

        List<Comment> comments = commentService.getBookComments(id);

        model.addAttribute("book", book);
        model.addAttribute("comments", comments);
        model.addAttribute("newComment", new Comment());

        logger.info("Rendering book details: id={}, title='{}', comments={}", 
                   id, book.getTitle(), comments.size());

        return "book-details"; // templates/book-details.ftl
    }

    /**
     * POST /books/{id}/comments - Додавання коментаря
     */
    @PostMapping("/{id}/comments")
    public String addComment(
            @PathVariable Long id,
            @ModelAttribute("newComment") Comment comment,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            Model model) {
        
        logger.debug("POST /books/{}/comments - author='{}'", id, comment.getAuthor());

        comment.setBookId(id);

        if (comment.getAuthor() == null || comment.getAuthor().trim().isEmpty()) {
            bindingResult.rejectValue("author", "error.author", "Автор обов'язковий");
        }
        if (comment.getText() == null || comment.getText().trim().isEmpty()) {
            bindingResult.rejectValue("text", "error.text", "Текст коментаря обов'язковий");
        }

        if (bindingResult.hasErrors()) {
            Book book = catalogService.getBook(id)
                    .orElseThrow(() -> new NotFoundException("Book not found"));
            List<Comment> comments = commentService.getBookComments(id);
            
            model.addAttribute("book", book);
            model.addAttribute("comments", comments);
            
            return "book-details";
        }

        try {
            commentService.addComment(comment);
            logger.info("Comment added to book {}: author='{}'", id, comment.getAuthor());
            
            redirectAttributes.addFlashAttribute("successMessage", "Коментар успішно додано!");
            
        } catch (Exception e) {
            logger.error("Error adding comment: {}", e.getMessage());
            redirectAttributes.addFlashAttribute("errorMessage", "Помилка при додаванні коментаря");
        }

        return "redirect:/books/" + id;
    }

    /**
     * POST /books/{bookId}/comments/{commentId}/delete - Видалення коментаря
     */
    @PostMapping("/{bookId}/comments/{commentId}/delete")
    public String deleteComment(
            @PathVariable Long bookId,
            @PathVariable Long commentId,
            RedirectAttributes redirectAttributes) {
        
        logger.debug("POST /books/{}/comments/{}/delete", bookId, commentId);

        try {
            commentService.deleteComment(commentId);
            logger.info("Comment deleted: id={}", commentId);
            
            redirectAttributes.addFlashAttribute("successMessage", "Коментар успішно видалено!");
            
        } catch (Exception e) {
            logger.error("Error deleting comment: {}", e.getMessage());
            redirectAttributes.addFlashAttribute("errorMessage", 
                "Не можна видалити коментар (минуло більше 24 годин)");
        }

        return "redirect:/books/" + bookId;
    }
}
