package com.guestbook.persistence.repository;

import com.guestbook.core.domain.Book;
import com.guestbook.core.domain.Page;
import com.guestbook.core.domain.PageRequest;
import com.guestbook.core.port.CatalogRepositoryPort;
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
public class JdbcCatalogRepository implements CatalogRepositoryPort {
    private static final Logger logger = LoggerFactory.getLogger(JdbcCatalogRepository.class);
    
    private final JdbcTemplate jdbcTemplate;

    public JdbcCatalogRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        initDatabase();
        logger.info("JdbcCatalogRepository initialized");
    }

    private void initDatabase() {
        String createTableSQL = """
            CREATE TABLE IF NOT EXISTS books (
                id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
                title VARCHAR(255) NOT NULL,
                author VARCHAR(255) NOT NULL,
                pub_year INT,
                created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
            )
            """;

        jdbcTemplate.execute(createTableSQL);
        logger.info("Books table initialized");
    }

    @Override
    public Page<Book> findAll(PageRequest pageRequest, String searchQuery) {
        long totalElements = count(searchQuery);
        
        String sql = buildSearchQuery(searchQuery, pageRequest);
        
        List<Book> books;
        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            String likePattern = "%" + searchQuery.trim() + "%";
            books = jdbcTemplate.query(sql, bookRowMapper(), 
                                      likePattern, likePattern, 
                                      pageRequest.getSize(), pageRequest.getOffset());
        } else {
            books = jdbcTemplate.query(sql, bookRowMapper(), 
                                      pageRequest.getSize(), pageRequest.getOffset());
        }

        return new Page<>(books, pageRequest.getPage(), pageRequest.getSize(), totalElements);
    }

    private String buildSearchQuery(String searchQuery, PageRequest pageRequest) {
        StringBuilder sql = new StringBuilder("SELECT id, title, author, pub_year, created_at FROM books");

        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            sql.append(" WHERE LOWER(title) LIKE LOWER(?) OR LOWER(author) LIKE LOWER(?)");
        }

        sql.append(" ORDER BY ").append(getSortColumn(pageRequest.getSortBy()));
        sql.append(pageRequest.getDirection() == PageRequest.SortDirection.DESC ? " DESC" : " ASC");
        sql.append(" LIMIT ? OFFSET ?");

        return sql.toString();
    }

    private String getSortColumn(String sortBy) {
        return switch (sortBy) {
            case "title" -> "title";
            case "author" -> "author";
            case "pubYear" -> "pub_year";
            default -> "created_at";
        };
    }

    @Override
    public Optional<Book> findById(Long id) {
        String sql = "SELECT id, title, author, pub_year, created_at FROM books WHERE id = ?";
        
        List<Book> books = jdbcTemplate.query(sql, bookRowMapper(), id);
        return books.isEmpty() ? Optional.empty() : Optional.of(books.get(0));
    }

    @Override
    public Book save(Book book) {
        String sql = "INSERT INTO books (title, author, pub_year, created_at) VALUES (?, ?, ?, ?)";
        
        KeyHolder keyHolder = new GeneratedKeyHolder();
        
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            if (book.getPubYear() != null) {
                ps.setInt(3, book.getPubYear());
            } else {
                ps.setNull(3, java.sql.Types.INTEGER);
            }
            ps.setTimestamp(4, Timestamp.valueOf(book.getCreatedAt()));
            return ps;
        }, keyHolder);

        // Отримання ID з KeyHolder (H2 повертає кілька ключів)
        if (keyHolder.getKeys() != null && keyHolder.getKeys().containsKey("ID")) {
            Number id = (Number) keyHolder.getKeys().get("ID");
            book.setId(id.longValue());
        } else if (keyHolder.getKey() != null) {
            book.setId(keyHolder.getKey().longValue());
        }
        
        logger.debug("Book saved with id: {}", book.getId());
        return book;
    }

    @Override
    public long count(String searchQuery) {
        StringBuilder sql = new StringBuilder("SELECT COUNT(*) FROM books");

        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            sql.append(" WHERE LOWER(title) LIKE LOWER(?) OR LOWER(author) LIKE LOWER(?)");
            String likePattern = "%" + searchQuery.trim() + "%";
            Long count = jdbcTemplate.queryForObject(sql.toString(), Long.class, likePattern, likePattern);
            return count != null ? count : 0;
        }

        Long count = jdbcTemplate.queryForObject(sql.toString(), Long.class);
        return count != null ? count : 0;
    }

    private RowMapper<Book> bookRowMapper() {
        return (rs, rowNum) -> {
            Book book = new Book();
            book.setId(rs.getLong("id"));
            book.setTitle(rs.getString("title"));
            book.setAuthor(rs.getString("author"));
            
            int pubYear = rs.getInt("pub_year");
            if (!rs.wasNull()) {
                book.setPubYear(pubYear);
            }
            
            book.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());
            return book;
        };
    }
}
