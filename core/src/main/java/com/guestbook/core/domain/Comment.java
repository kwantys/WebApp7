package com.guestbook.core.domain;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;
import java.util.Objects;

public class Comment {
    private Long id;

    @NotNull(message = "Book ID is required")
    private Long bookId;

    @NotBlank(message = "Author is required")
    @Size(max = 64, message = "Author must be at most 64 characters")
    private String author;

    @NotBlank(message = "Text is required")
    @Size(max = 1000, message = "Text must be at most 1000 characters")
    private String text;

    private LocalDateTime createdAt;

    public Comment() {
        this.createdAt = LocalDateTime.now();
    }

    public Comment(Long bookId, String author, String text) {
        this();
        this.bookId = bookId;
        this.author = author;
        this.text = text;
    }

    public boolean canBeDeleted() {
        if (createdAt == null) return false;
        LocalDateTime deadline = createdAt.plusHours(24);
        return LocalDateTime.now().isBefore(deadline);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }
    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }
    public String getText() { return text; }
    public void setText(String text) { this.text = text; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Comment comment = (Comment) o;
        return Objects.equals(id, comment.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
