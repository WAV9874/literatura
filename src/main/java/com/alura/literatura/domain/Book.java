package com.alura.literatura.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;

@Entity
@Table(name = "books",
        uniqueConstraints = @UniqueConstraint(name="uk_book_title_author", columnNames = {"title","author_id"}))
public class Book {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank @Column(nullable = false)
    private String title;

    @Column(length = 10)
    private String language;         // conservamos solo el primer idioma

    private Integer downloadCount;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "author_id")
    private Author author;

    public Book() {}
    public Book(String title, String language, Integer downloadCount, Author author) {
        this.title = title; this.language = language; this.downloadCount = downloadCount; this.author = author;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getLanguage() { return language; }
    public Integer getDownloadCount() { return downloadCount; }
    public Author getAuthor() { return author; }
    public void setTitle(String title) { this.title = title; }
    public void setLanguage(String language) { this.language = language; }
    public void setDownloadCount(Integer downloadCount) { this.downloadCount = downloadCount; }
    public void setAuthor(Author author) { this.author = author; }

    @Override public String toString() {
        return title + " | " + (language!=null?language:"N/D") + " | descargas: " +
                (downloadCount!=null?downloadCount:0) + " | autor: " + (author!=null?author.getName():"N/D");
    }
}

