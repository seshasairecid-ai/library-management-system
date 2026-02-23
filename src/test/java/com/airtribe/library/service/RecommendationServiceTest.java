package com.airtribe.library.service;

import com.airtribe.library.factory.LibraryEntityFactory;
import com.airtribe.library.model.Book;
import com.airtribe.library.model.Patron;
import com.airtribe.library.recommendation.PopularityBasedRecommendationStrategy;
import com.airtribe.library.recommendation.PreferenceBasedRecommendationStrategy;
import com.airtribe.library.repository.BookRepository;
import com.airtribe.library.repository.BorrowRecordRepository;
import com.airtribe.library.repository.PatronRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.List;

class RecommendationServiceTest {

    @Test
    void preferenceAndPopularityStrategiesShouldReturnDifferentResults() {
        LibraryEntityFactory factory = new LibraryEntityFactory();
        BookRepository bookRepository = new BookRepository();
        PatronRepository patronRepository = new PatronRepository();
        BorrowRecordRepository borrowRecordRepository = new BorrowRecordRepository();

        BookService bookService = new BookService(bookRepository);
        PatronService patronService = new PatronService(patronRepository);
        ReservationService reservationService = new ReservationService(patronService);
        LendingService lendingService = new LendingService(bookService, patronService, borrowRecordRepository, reservationService);

        Book cleanCode = factory.createBook("Clean Code", "Robert C. Martin", "ISBN-001", 2008, "BR-1");
        Book effectiveJava = factory.createBook("Effective Java", "Joshua Bloch", "ISBN-002", 2018, "BR-1");
        Book cleanArchitecture = factory.createBook("Clean Architecture", "Robert C. Martin", "ISBN-003", 2017, "BR-1");
        bookService.addBook(cleanCode);
        bookService.addBook(effectiveJava);
        bookService.addBook(cleanArchitecture);

        Patron alice = factory.createPatron("P-1", "Alice", "alice@example.com");
        alice.getPreferredAuthors().add("Robert C. Martin");
        patronService.addPatron(alice);

        Patron bob = factory.createPatron("P-2", "Bob", "bob@example.com");
        patronService.addPatron(bob);

        lendingService.checkout("ISBN-002", "P-2");
        lendingService.returnBook("ISBN-002");

        RecommendationService recommendationService = new RecommendationService(
                new PreferenceBasedRecommendationStrategy(), bookService, patronService, lendingService
        );

        List<Book> pref = recommendationService.recommend("P-1", 3);
        Assertions.assertTrue(pref.stream().allMatch(book -> "Robert C. Martin".equals(book.getAuthor())));

        recommendationService.setRecommendationStrategy(new PopularityBasedRecommendationStrategy());
        List<Book> pop = recommendationService.recommend("P-1", 3);
        Assertions.assertEquals("ISBN-002", pop.get(0).getIsbn());
    }
}
