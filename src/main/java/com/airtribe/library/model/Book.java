package com.airtribe.library.model;

import java.util.Objects;

public class Book {
    private String title;
    private String author;
    private final String isbn;
    private int publicationYear;
    private String branchId;
    private BookStatus status;

    public Book(String title, String author, String isbn, int publicationYear, String branchId) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.branchId = branchId;
        this.status = BookStatus.AVAILABLE;
    }

    public String getTitle() { return title; }

    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }

    public void setAuthor(String author) { this.author = author; }

    public String getIsbn() { return isbn; }

    public int getPublicationYear() { return publicationYear; }

    public void setPublicationYear(int publicationYear) { this.publicationYear = publicationYear; }

    public String getBranchId() { return branchId; }

    public void setBranchId(String branchId) { this.branchId = branchId; }

    public BookStatus getStatus() { return status; }

    public void setStatus(BookStatus status) { this.status = status; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Book book)) return false;
        return Objects.equals(isbn, book.isbn);
    }

    @Override
    public int hashCode() { return Objects.hash(isbn); }
}
