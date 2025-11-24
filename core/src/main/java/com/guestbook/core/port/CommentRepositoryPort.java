package com.guestbook.core.port;
import com.guestbook.core.domain.Comment;
import java.util.List;
import java.util.Optional;

public interface CommentRepositoryPort {
    List<Comment> findByBookId(Long bookId);
    Optional<Comment> findById(Long id);
    Comment save(Comment comment);
    void deleteById(Long id);
    boolean existsById(Long id);
}
