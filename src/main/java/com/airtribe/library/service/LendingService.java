package com.airtribe.library.service;

import com.airtribe.library.model.Book;
import com.airtribe.library.model.BookStatus;
import com.airtribe.library.model.BorrowRecord;
import com.airtribe.library.model.Patron;
import com.airtribe.library.repository.BorrowRecordRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class LendingService {
    private static final Logger logger = LoggerFactory.getLogger(LendingService.class);

    private final BookService bookService;
    private final PatronService patronService;
    private final BorrowRecordRepository borrowRecordRepository;
    private final ReservationService reservationService;
    private final Map<String, Integer> borrowFrequencyByIsbn = new HashMap<>();

    public LendingService(BookService bookService,
                          PatronService patronService,
                          BorrowRecordRepository borrowRecordRepository,
                          ReservationService reservationService) {
        this.bookService = bookService;
        this.patronService = patronService;
        this.borrowRecordRepository = borrowRecordRepository;
        this.reservationService = reservationService;
    }

    public void checkout(String isbn, String patronId) {
        Book book = bookService.findByIsbn(isbn)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + isbn));
        Patron patron = patronService.getPatron(patronId);

        if (book.getStatus() != BookStatus.AVAILABLE) {
            throw new IllegalStateException("Book is not available for checkout: " + isbn);
        }

        book.setStatus(BookStatus.BORROWED);
        borrowRecordRepository.save(new BorrowRecord(isbn, patronId, LocalDate.now()));
        borrowFrequencyByIsbn.merge(isbn, 1, Integer::sum);
        patron.addBorrowedBook(isbn);

        logger.info("Checkout complete: isbn={}, patronId={}", isbn, patronId);
    }

    public void returnBook(String isbn) {
        Book book = bookService.findByIsbn(isbn)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + isbn));

        BorrowRecord record = borrowRecordRepository.findActiveByIsbn(isbn)
                .orElseThrow(() -> new IllegalStateException("No active borrow record for: " + isbn));

        record.markReturned(LocalDate.now());
        book.setStatus(BookStatus.AVAILABLE);
        logger.info("Return complete: isbn={}, previousPatron={}", isbn, record.getPatronId());

        reservationService.notifyNextPatron(book);
    }

    public Map<String, Integer> borrowFrequencyByIsbn() {
        return Map.copyOf(borrowFrequencyByIsbn);
    }
}
