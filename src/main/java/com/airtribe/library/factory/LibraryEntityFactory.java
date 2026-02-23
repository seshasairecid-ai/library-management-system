package com.airtribe.library.factory;

import com.airtribe.library.model.Book;
import com.airtribe.library.model.Branch;
import com.airtribe.library.model.Patron;

public class LibraryEntityFactory {
    public Book createBook(String title, String author, String isbn, int publicationYear, String branchId) {
        return new Book(title, author, isbn, publicationYear, branchId);
    }

    public Patron createPatron(String patronId, String name, String email) {
        return new Patron(patronId, name, email);
    }

    public Branch createBranch(String branchId, String name) {
        return new Branch(branchId, name);
    }
}
