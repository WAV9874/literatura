package com.alura.literatura.repository;

import com.alura.literatura.domain.Author;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    Optional<Author> findByNameIgnoreCase(String name);

    // Derived query: autores vivos en un año
    // (birthYear <= year AND deathYear IS NULL) OR (birthYear <= year AND deathYear >= year)
    List<Author> findByBirthYearLessThanEqualAndDeathYearIsNullOrBirthYearLessThanEqualAndDeathYearGreaterThanEqual(
            int year1, int year2, int year3
    );
}
