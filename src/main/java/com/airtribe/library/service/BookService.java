package com.airtribe.library.service;

import com.airtribe.library.model.Book;
import com.airtribe.library.repository.BookRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Collectors;

public class BookService {
    private static final Logger logger = LoggerFactory.getLogger(BookService.class);
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void addBook(Book book) {
        bookRepository.save(book);
        logger.info("Book added: {} ({})", book.getTitle(), book.getIsbn());
    }

    public void updateBook(String isbn, String title, String author, int publicationYear) {
        Book book = bookRepository.findByIsbn(isbn)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + isbn));
        book.setTitle(title);
        book.setAuthor(author);
        book.setPublicationYear(publicationYear);
        logger.info("Book updated: {}", isbn);
    }

    public void removeBook(String isbn) {
        bookRepository.deleteByIsbn(isbn);
        logger.info("Book removed: {}", isbn);
    }

    public Optional<Book> findByIsbn(String isbn) {
        return bookRepository.findByIsbn(isbn);
    }

    public List<Book> searchByTitle(String titlePart) {
        String q = titlePart.toLowerCase(Locale.ROOT);
        return bookRepository.findAll().stream()
                .filter(book -> book.getTitle().toLowerCase(Locale.ROOT).contains(q))
                .collect(Collectors.toList());
    }

    public List<Book> searchByAuthor(String authorPart) {
        String q = authorPart.toLowerCase(Locale.ROOT);
        return bookRepository.findAll().stream()
                .filter(book -> book.getAuthor().toLowerCase(Locale.ROOT).contains(q))
                .collect(Collectors.toList());
    }

    public List<Book> findAll() {
        return List.copyOf(bookRepository.findAll());
    }
}
