package com.alura.literatura.service;

import com.alura.literatura.domain.Author;
import com.alura.literatura.domain.Book;
import com.alura.literatura.dto.GutendexBookDto;
import com.alura.literatura.dto.GutendexResponse;
import com.alura.literatura.http.GutendexClient;
import com.alura.literatura.repository.AuthorRepository;
import com.alura.literatura.repository.BookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LibraryService {

    private final GutendexClient client = new GutendexClient();
    private final AuthorRepository authorRepo;
    private final BookRepository bookRepo;

    public LibraryService(AuthorRepository authorRepo, BookRepository bookRepo) {
        this.authorRepo = authorRepo;
        this.bookRepo = bookRepo;
    }

    /**
     * Busca por título en Gutendex y guarda SOLO el primer resultado.
     * Toma solo el primer autor y el primer idioma (regla del challenge).
     */
    @Transactional
    public String searchAndSaveFirstByTitle(String title) {
        GutendexResponse resp = client.searchBooks(title);
        if (resp == null || resp.getResults() == null || resp.getResults().isEmpty()) {
            return "No se encontraron resultados para: " + title;
        }

        GutendexBookDto b = resp.getResults().get(0);

        // Primer autor (o “Autor desconocido”)
        String authorName = (b.getAuthors() != null && !b.getAuthors().isEmpty())
                ? b.getAuthors().get(0).getName()
                : "Autor desconocido";
        Integer birth = (b.getAuthors() != null && !b.getAuthors().isEmpty())
                ? b.getAuthors().get(0).getBirthYear()
                : null;
        Integer death = (b.getAuthors() != null && !b.getAuthors().isEmpty())
                ? b.getAuthors().get(0).getDeathYear()
                : null;

        // Evitar duplicados por (título + autor)
        if (bookRepo.existsByTitleIgnoreCaseAndAuthor_NameIgnoreCase(b.getTitle(), authorName)) {
            return "Ya existía: " + b.getTitle() + " - " + authorName;
        }

        // Buscar/crear autor
        Author author = authorRepo.findByNameIgnoreCase(authorName)
                .orElseGet(() -> authorRepo.save(new Author(authorName, birth, death)));

        // Primer idioma (o null)
        String lang = (b.getLanguages() != null && !b.getLanguages().isEmpty())
                ? b.getLanguages().get(0)
                : null;

        Integer downloads = (b.getDownloadCount() != null) ? b.getDownloadCount() : 0;

        Book book = new Book(b.getTitle(), lang, downloads, author);
        bookRepo.save(book);

        return "Guardado: " + book.toString();
    }

    @Transactional(readOnly = true)
    public List<Book> listAllBooks() {
        // Funciona bien si en Book.java dejaste @ManyToOne(fetch = FetchType.EAGER)
        return bookRepo.findAll();
    }

    @Transactional(readOnly = true)
    public List<Author> listAllAuthors() {
        return authorRepo.findAll();
    }

    /**
     * Derived query (requisito del reto):
     * (birthYear <= year AND deathYear IS NULL) OR (birthYear <= year AND deathYear >= year)
     */
    @Transactional(readOnly = true)
    public List<Author> listAliveInYear(int year) {
        return authorRepo
                .findByBirthYearLessThanEqualAndDeathYearIsNullOrBirthYearLessThanEqualAndDeathYearGreaterThanEqual(
                        year, year, year
                );
    }

    @Transactional(readOnly = true)
    public List<Book> listByLanguage(String lang) {
        return bookRepo.findByLanguageIgnoreCase(lang);
    }

    @Transactional(readOnly = true)
    public long countByLanguage(String lang) {
        return bookRepo.countByLanguageIgnoreCase(lang);
    }

    @Transactional(readOnly = true)
    public List<Book> top10() {
        return bookRepo.findTop10ByOrderByDownloadCountDesc();
    }
}
