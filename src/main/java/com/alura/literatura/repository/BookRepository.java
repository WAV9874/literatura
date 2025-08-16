package com.alura.literatura.repository;

import com.alura.literatura.domain.Book;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    List<Book> findByLanguageIgnoreCase(String language);
    boolean existsByTitleIgnoreCaseAndAuthor_NameIgnoreCase(String title, String authorName);
    long countByLanguageIgnoreCase(String language);
    List<Book> findTop10ByOrderByDownloadCountDesc();
}

