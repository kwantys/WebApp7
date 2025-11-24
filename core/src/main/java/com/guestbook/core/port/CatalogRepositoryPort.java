package com.guestbook.core.port;
import com.guestbook.core.domain.Book;
import com.guestbook.core.domain.Page;
import com.guestbook.core.domain.PageRequest;
import java.util.Optional;

public interface CatalogRepositoryPort {
    Page<Book> findAll(PageRequest pageRequest, String searchQuery);
    Optional<Book> findById(Long id);
    Book save(Book book);
    long count(String searchQuery);
}
