package com.guestbook.persistence.repository;

import com.guestbook.core.domain.Comment;
import com.guestbook.core.port.CommentRepositoryPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.List;
import java.util.Optional;

@Repository
public class JdbcCommentRepository implements CommentRepositoryPort {
    private static final Logger logger = LoggerFactory.getLogger(JdbcCommentRepository.class);
    
    private final JdbcTemplate jdbcTemplate;

    public JdbcCommentRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        initDatabase();
        logger.info("JdbcCommentRepository initialized");
    }

    private void initDatabase() {
        String createTableSQL = """
            CREATE TABLE IF NOT EXISTS comments (
                id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                book_id BIGINT NOT NULL,
                author VARCHAR(64) NOT NULL,
                text VARCHAR(1000) NOT NULL,
                created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
                FOREIGN KEY (book_id) REFERENCES books(id)
            )
            """;

        jdbcTemplate.execute(createTableSQL);
        logger.info("Comments table initialized");
    }

    @Override
    public List<Comment> findByBookId(Long bookId) {
        String sql = "SELECT id, book_id, author, text, created_at FROM comments " +
                    "WHERE book_id = ? ORDER BY created_at DESC";
        
        return jdbcTemplate.query(sql, commentRowMapper(), bookId);
    }

    @Override
    public Optional<Comment> findById(Long id) {
        String sql = "SELECT id, book_id, author, text, created_at FROM comments WHERE id = ?";
        
        List<Comment> comments = jdbcTemplate.query(sql, commentRowMapper(), id);
        return comments.isEmpty() ? Optional.empty() : Optional.of(comments.get(0));
    }

    @Override
    public Comment save(Comment comment) {
        String sql = "INSERT INTO comments (book_id, author, text, created_at) VALUES (?, ?, ?, ?)";
        
        KeyHolder keyHolder = new GeneratedKeyHolder();
        
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setLong(1, comment.getBookId());
            ps.setString(2, comment.getAuthor());
            ps.setString(3, comment.getText());
            ps.setTimestamp(4, Timestamp.valueOf(comment.getCreatedAt()));
            return ps;
        }, keyHolder);

        // Отримання ID з KeyHolder (H2 повертає кілька ключів)
        if (keyHolder.getKeys() != null && keyHolder.getKeys().containsKey("ID")) {
            Number id = (Number) keyHolder.getKeys().get("ID");
            comment.setId(id.longValue());
        } else if (keyHolder.getKey() != null) {
            comment.setId(keyHolder.getKey().longValue());
        }
        
        logger.debug("Comment saved with id: {}", comment.getId());
        return comment;
    }

    @Override
    public void deleteById(Long id) {
        String sql = "DELETE FROM comments WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    @Override
    public boolean existsById(Long id) {
        String sql = "SELECT COUNT(*) FROM comments WHERE id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, id);
        return count != null && count > 0;
    }

    private RowMapper<Comment> commentRowMapper() {
        return (rs, rowNum) -> {
            Comment comment = new Comment();
            comment.setId(rs.getLong("id"));
            comment.setBookId(rs.getLong("book_id"));
            comment.setAuthor(rs.getString("author"));
            comment.setText(rs.getString("text"));
            comment.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
            return comment;
        };
    }
}
