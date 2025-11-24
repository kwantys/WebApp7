package com.guestbook.core.service;

import com.guestbook.core.domain.Book;
import com.guestbook.core.domain.Page;
import com.guestbook.core.domain.PageRequest;
import com.guestbook.core.port.CatalogRepositoryPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CatalogService {
    private static final Logger logger = LoggerFactory.getLogger(CatalogService.class);
    private final CatalogRepositoryPort catalogRepository;

    public CatalogService(CatalogRepositoryPort catalogRepository) {
        this.catalogRepository = catalogRepository;
        logger.info("CatalogService initialized");
    }

    public Page<Book> searchBooks(PageRequest pageRequest, String query) {
        logger.debug("Searching books: query='{}', page={}", query, pageRequest.getPage());
        return catalogRepository.findAll(pageRequest, query);
    }

    public Optional<Book> getBook(Long id) {
        logger.debug("Getting book by id={}", id);
        return catalogRepository.findById(id);
    }

    public Book addBook(Book book) {
        validateBook(book);
        
        Book savedBook = catalogRepository.save(book);
        logger.info("New book added: id={}, title='{}'", savedBook.getId(), savedBook.getTitle());
        
        return savedBook;
    }

    private void validateBook(Book book) {
        if (book == null) {
            throw new ValidationException("Book cannot be null");
        }
        if (book.getTitle() == null || book.getTitle().trim().isEmpty()) {
            throw new ValidationException("Title is required");
        }
        if (book.getTitle().length() > 255) {
            throw new ValidationException("Title must be at most 255 characters");
        }
        if (book.getAuthor() == null || book.getAuthor().trim().isEmpty()) {
            throw new ValidationException("Author is required");
        }
        if (book.getAuthor().length() > 255) {
            throw new ValidationException("Author must be at most 255 characters");
        }
        if (book.getPubYear() != null) {
            int currentYear = java.time.Year.now().getValue();
            if (book.getPubYear() < 1000 || book.getPubYear() > currentYear) {
                throw new ValidationException("Publication year must be between 1000 and " + currentYear);
            }
        }
    }
}
