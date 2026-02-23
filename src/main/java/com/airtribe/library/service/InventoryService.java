package com.airtribe.library.service;

import com.airtribe.library.model.Book;
import com.airtribe.library.model.BookStatus;

import java.util.List;
import java.util.stream.Collectors;

public class InventoryService {
    private final BookService bookService;

    public InventoryService(BookService bookService) {
        this.bookService = bookService;
    }

    public List<Book> availableBooks() {
        return byStatus(BookStatus.AVAILABLE);
    }

    public List<Book> borrowedBooks() {
        return byStatus(BookStatus.BORROWED);
    }

    private List<Book> byStatus(BookStatus status) {
        return bookService.findAll().stream()
                .filter(book -> book.getStatus() == status)
                .collect(Collectors.toList());
    }
}
