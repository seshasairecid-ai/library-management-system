package com.airtribe.library.model;

import java.time.LocalDate;

public class BorrowRecord {
    private final String isbn;
    private final String patronId;
    private final LocalDate checkoutDate;
    private LocalDate returnDate;

    public BorrowRecord(String isbn, String patronId, LocalDate checkoutDate) {
        this.isbn = isbn;
        this.patronId = patronId;
        this.checkoutDate = checkoutDate;
    }

    public String getIsbn() { return isbn; }

    public String getPatronId() { return patronId; }

    public LocalDate getCheckoutDate() { return checkoutDate; }

    public LocalDate getReturnDate() { return returnDate; }

    public void markReturned(LocalDate date) { this.returnDate = date; }

    public boolean isReturned() { return returnDate != null; }
}
