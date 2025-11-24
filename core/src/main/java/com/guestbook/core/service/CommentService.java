package com.guestbook.core.service;

import com.guestbook.core.domain.Comment;
import com.guestbook.core.port.CommentRepositoryPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CommentService {
    private static final Logger logger = LoggerFactory.getLogger(CommentService.class);
    private final CommentRepositoryPort commentRepository;

    public CommentService(CommentRepositoryPort commentRepository) {
        this.commentRepository = commentRepository;
        logger.info("CommentService initialized");
    }

    public List<Comment> getBookComments(Long bookId) {
        logger.debug("Getting comments for book id={}", bookId);
        return commentRepository.findByBookId(bookId);
    }

    public Optional<Comment> getComment(Long id) {
        logger.debug("Getting comment by id={}", id);
        return commentRepository.findById(id);
    }

    public Comment addComment(Comment comment) {
        validateComment(comment);
        
        Comment savedComment = commentRepository.save(comment);
        logger.info("New comment added: id={}, bookId={}", savedComment.getId(), savedComment.getBookId());
        
        return savedComment;
    }

    public void deleteComment(Long id) {
        Optional<Comment> commentOpt = commentRepository.findById(id);
        
        if (commentOpt.isEmpty()) {
            logger.warn("Attempt to delete non-existent comment: id={}", id);
            throw new NotFoundException("Comment not found with id: " + id);
        }
        
        Comment comment = commentOpt.get();
        
        if (!comment.canBeDeleted()) {
            logger.warn("Attempt to delete comment outside 24h window: id={}", id);
            throw new BusinessRuleException("Comment can only be deleted within 24 hours of creation");
        }
        
        commentRepository.deleteById(id);
        logger.info("Comment deleted: id={}", id);
    }

    private void validateComment(Comment comment) {
        if (comment == null) {
            throw new ValidationException("Comment cannot be null");
        }
        if (comment.getBookId() == null) {
            throw new ValidationException("Book ID is required");
        }
        if (comment.getAuthor() == null || comment.getAuthor().trim().isEmpty()) {
            throw new ValidationException("Author is required");
        }
        if (comment.getAuthor().length() > 64) {
            throw new ValidationException("Author must be at most 64 characters");
        }
        if (comment.getText() == null || comment.getText().trim().isEmpty()) {
            throw new ValidationException("Text is required");
        }
        if (comment.getText().length() > 1000) {
            throw new ValidationException("Text must be at most 1000 characters");
        }
    }
}
