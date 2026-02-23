package com.airtribe.library.service;

import com.airtribe.library.model.Book;
import com.airtribe.library.model.BookStatus;
import com.airtribe.library.model.Branch;
import com.airtribe.library.repository.BranchRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class BranchService {
    private static final Logger logger = LoggerFactory.getLogger(BranchService.class);
    private final BranchRepository branchRepository;
    private final BookService bookService;

    public BranchService(BranchRepository branchRepository, BookService bookService) {
        this.branchRepository = branchRepository;
        this.bookService = bookService;
    }

    public void addBranch(Branch branch) {
        branchRepository.save(branch);
        logger.info("Branch added: {} ({})", branch.getName(), branch.getBranchId());
    }

    public Branch getBranch(String branchId) {
        return branchRepository.findById(branchId)
                .orElseThrow(() -> new IllegalArgumentException("Branch not found: " + branchId));
    }

    public void transferBook(String isbn, String sourceBranchId, String destinationBranchId) {
        Book book = bookService.findByIsbn(isbn)
                .orElseThrow(() -> new IllegalArgumentException("Book not found: " + isbn));

        if (!book.getBranchId().equals(sourceBranchId)) {
            throw new IllegalArgumentException("Book is not in source branch");
        }
        if (book.getStatus() != BookStatus.AVAILABLE) {
            throw new IllegalStateException("Only available books can be transferred");
        }

        Branch source = getBranch(sourceBranchId);
        Branch destination = getBranch(destinationBranchId);

        book.setStatus(BookStatus.IN_TRANSFER);
        source.getInventoryIsbns().remove(isbn);
        destination.getInventoryIsbns().add(isbn);
        book.setBranchId(destinationBranchId);
        book.setStatus(BookStatus.AVAILABLE);

        logger.info("Transferred book {} from {} to {}", isbn, sourceBranchId, destinationBranchId);
    }
}
