package com.airtribe.library;

import com.airtribe.library.factory.LibraryEntityFactory;
import com.airtribe.library.model.Book;
import com.airtribe.library.model.Branch;
import com.airtribe.library.model.Patron;
import com.airtribe.library.observer.NotificationService;
import com.airtribe.library.recommendation.PopularityBasedRecommendationStrategy;
import com.airtribe.library.recommendation.PreferenceBasedRecommendationStrategy;
import com.airtribe.library.repository.BookRepository;
import com.airtribe.library.repository.BorrowRecordRepository;
import com.airtribe.library.repository.BranchRepository;
import com.airtribe.library.repository.PatronRepository;
import com.airtribe.library.service.BookService;
import com.airtribe.library.service.BranchService;
import com.airtribe.library.service.InventoryService;
import com.airtribe.library.service.LendingService;
import com.airtribe.library.service.LibraryService;
import com.airtribe.library.service.PatronService;
import com.airtribe.library.service.RecommendationService;
import com.airtribe.library.service.ReservationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LibraryApplication {
    private static final Logger logger = LoggerFactory.getLogger(LibraryApplication.class);

    public static void main(String[] args) {
        LibraryEntityFactory factory = new LibraryEntityFactory();
        BookRepository bookRepository = new BookRepository();
        PatronRepository patronRepository = new PatronRepository();
        BranchRepository branchRepository = new BranchRepository();
        BorrowRecordRepository borrowRecordRepository = new BorrowRecordRepository();

        BookService bookService = new BookService(bookRepository);
        PatronService patronService = new PatronService(patronRepository);
        BranchService branchService = new BranchService(branchRepository, bookService);
        ReservationService reservationService = new ReservationService(patronService);
        reservationService.addObserver(new NotificationService());
        LendingService lendingService = new LendingService(bookService, patronService, borrowRecordRepository, reservationService);
        InventoryService inventoryService = new InventoryService(bookService);
        LibraryService libraryService = new LibraryService(bookService, branchService);
        RecommendationService recommendationService = new RecommendationService(
                new PreferenceBasedRecommendationStrategy(), bookService, patronService, lendingService
        );

        Branch downtown = factory.createBranch("BR-001", "Downtown Branch");
        Branch north = factory.createBranch("BR-002", "North Branch");
        branchService.addBranch(downtown);
        branchService.addBranch(north);

        Book cleanCode = factory.createBook("Clean Code", "Robert C. Martin", "ISBN-001", 2008, downtown.getBranchId());
        Book effectiveJava = factory.createBook("Effective Java", "Joshua Bloch", "ISBN-002", 2018, downtown.getBranchId());
        Book cleanArchitecture = factory.createBook("Clean Architecture", "Robert C. Martin", "ISBN-003", 2017, north.getBranchId());

        libraryService.addBookToBranch(cleanCode, downtown.getBranchId());
        libraryService.addBookToBranch(effectiveJava, downtown.getBranchId());
        libraryService.addBookToBranch(cleanArchitecture, north.getBranchId());

        Patron alice = factory.createPatron("P-100", "Alice", "alice@example.com");
        alice.getPreferredAuthors().add("Robert C. Martin");
        Patron bob = factory.createPatron("P-200", "Bob", "bob@example.com");
        patronService.addPatron(alice);
        patronService.addPatron(bob);

        lendingService.checkout("ISBN-001", "P-100");
        reservationService.reserveBook("ISBN-001", "P-200");
        lendingService.returnBook("ISBN-001");

        logger.info("Available books: {}", inventoryService.availableBooks().size());
        logger.info("Borrowed books: {}", inventoryService.borrowedBooks().size());

        recommendationService.recommend("P-100", 3)
                .forEach(book -> logger.info("Preference recommendation for Alice: {}", book.getTitle()));

        recommendationService.setRecommendationStrategy(new PopularityBasedRecommendationStrategy());
        recommendationService.recommend("P-200", 3)
                .forEach(book -> logger.info("Popularity recommendation for Bob: {}", book.getTitle()));

        branchService.transferBook("ISBN-002", "BR-001", "BR-002");
    }
}
