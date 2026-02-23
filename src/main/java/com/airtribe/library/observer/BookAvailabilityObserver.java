package com.airtribe.library.observer;

import com.airtribe.library.model.Book;
import com.airtribe.library.model.Patron;

public interface BookAvailabilityObserver {
    void onBookAvailable(Book book, Patron patron);
}
