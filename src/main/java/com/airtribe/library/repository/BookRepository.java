package com.airtribe.library.repository;

import com.airtribe.library.model.Book;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class BookRepository {
    private final Map<String, Book> booksByIsbn = new ConcurrentHashMap<>();

    public void save(Book book) {
        booksByIsbn.put(book.getIsbn(), book);
    }

    public Optional<Book> findByIsbn(String isbn) {
        return Optional.ofNullable(booksByIsbn.get(isbn));
    }

    public void deleteByIsbn(String isbn) {
        booksByIsbn.remove(isbn);
    }

    public Collection<Book> findAll() {
        return booksByIsbn.values();
    }
}
