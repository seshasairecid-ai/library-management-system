package com.airtribe.library.observer;

import com.airtribe.library.model.Book;
import com.airtribe.library.model.Patron;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NotificationService implements BookAvailabilityObserver {
    private static final Logger logger = LoggerFactory.getLogger(NotificationService.class);

    @Override
    public void onBookAvailable(Book book, Patron patron) {
        logger.info("Notification sent to {} ({}): '{}' is now available.",
                patron.getName(), patron.getEmail(), book.getTitle());
    }
}
