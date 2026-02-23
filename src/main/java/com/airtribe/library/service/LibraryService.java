package com.airtribe.library.service;

import com.airtribe.library.model.Book;
import com.airtribe.library.model.Branch;

public class LibraryService {
    private final BookService bookService;
    private final BranchService branchService;

    public LibraryService(BookService bookService, BranchService branchService) {
        this.bookService = bookService;
        this.branchService = branchService;
    }

    public void addBookToBranch(Book book, String branchId) {
        Branch branch = branchService.getBranch(branchId);
        book.setBranchId(branchId);
        branch.getInventoryIsbns().add(book.getIsbn());
        bookService.addBook(book);
    }
}
