package com.airtribe.library.service;

import com.airtribe.library.factory.LibraryEntityFactory;
import com.airtribe.library.model.Book;
import com.airtribe.library.model.BookStatus;
import com.airtribe.library.model.Patron;
import com.airtribe.library.observer.BookAvailabilityObserver;
import com.airtribe.library.repository.BookRepository;
import com.airtribe.library.repository.BorrowRecordRepository;
import com.airtribe.library.repository.PatronRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

class LendingServiceTest {

    @Test
    void checkoutAndReturnShouldChangeStatusAndNotifyReservation() {
        LibraryEntityFactory factory = new LibraryEntityFactory();
        BookRepository bookRepository = new BookRepository();
        PatronRepository patronRepository = new PatronRepository();
        BorrowRecordRepository borrowRecordRepository = new BorrowRecordRepository();

        BookService bookService = new BookService(bookRepository);
        PatronService patronService = new PatronService(patronRepository);
        ReservationService reservationService = new ReservationService(patronService);
        LendingService lendingService = new LendingService(bookService, patronService, borrowRecordRepository, reservationService);

        List<String> notifications = new ArrayList<>();
        BookAvailabilityObserver observer = (book, patron) -> notifications.add(book.getIsbn() + ":" + patron.getPatronId());
        reservationService.addObserver(observer);

        Book book = factory.createBook("Clean Code", "Robert C. Martin", "ISBN-001", 2008, "BR-1");
        Patron borrower = factory.createPatron("P-1", "Borrower", "borrower@example.com");
        Patron waiter = factory.createPatron("P-2", "Waiter", "waiter@example.com");

        bookService.addBook(book);
        patronService.addPatron(borrower);
        patronService.addPatron(waiter);

        lendingService.checkout("ISBN-001", "P-1");
        Assertions.assertEquals(BookStatus.BORROWED, book.getStatus());

        reservationService.reserveBook("ISBN-001", "P-2");
        lendingService.returnBook("ISBN-001");

        Assertions.assertEquals(BookStatus.AVAILABLE, book.getStatus());
        Assertions.assertEquals(1, notifications.size());
        Assertions.assertEquals("ISBN-001:P-2", notifications.get(0));
    }
}
