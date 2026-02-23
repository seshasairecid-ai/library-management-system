package com.airtribe.library.service;

import com.airtribe.library.model.Patron;
import com.airtribe.library.repository.PatronRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class PatronService {
    private static final Logger logger = LoggerFactory.getLogger(PatronService.class);
    private final PatronRepository patronRepository;

    public PatronService(PatronRepository patronRepository) {
        this.patronRepository = patronRepository;
    }

    public void addPatron(Patron patron) {
        patronRepository.save(patron);
        logger.info("Patron added: {} ({})", patron.getName(), patron.getPatronId());
    }

    public Patron getPatron(String patronId) {
        return patronRepository.findById(patronId)
                .orElseThrow(() -> new IllegalArgumentException("Patron not found: " + patronId));
    }

    public void updatePatron(String patronId, String name, String email) {
        Patron patron = getPatron(patronId);
        patron.setName(name);
        patron.setEmail(email);
        logger.info("Patron updated: {}", patronId);
    }

    public List<String> getBorrowHistory(String patronId) {
        return List.copyOf(getPatron(patronId).getBorrowingHistory());
    }
}
