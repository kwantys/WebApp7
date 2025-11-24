package com.guestbook.core.domain;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.Objects;

public class Book {
    private Long id;

    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title must be at most 255 characters")
    private String title;

    @NotBlank(message = "Author is required")
    @Size(max = 255, message = "Author must be at most 255 characters")
    private String author;

    @Min(value = 1000, message = "Publication year must be at least 1000")
    @Max(value = 2025, message = "Publication year must be at most 2025")
    private Integer pubYear;

    private LocalDateTime createdAt;

    public Book() {
        this.createdAt = LocalDateTime.now();
    }

    public Book(String title, String author, Integer pubYear) {
        this();
        this.title = title;
        this.author = author;
        this.pubYear = pubYear;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public Integer getPubYear() { return pubYear; }
    public void setPubYear(Integer pubYear) { this.pubYear = pubYear; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return Objects.equals(id, book.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
