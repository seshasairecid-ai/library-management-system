package com.airtribe.library.service;

import com.airtribe.library.model.Book;
import com.airtribe.library.model.Patron;
import com.airtribe.library.observer.BookAvailabilityObserver;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class ReservationService {
    private final PatronService patronService;
    private final List<BookAvailabilityObserver> observers = new ArrayList<>();
    private final Map<String, Queue<String>> reservationQueueByIsbn = new HashMap<>();

    public ReservationService(PatronService patronService) {
        this.patronService = patronService;
    }

    public void addObserver(BookAvailabilityObserver observer) {
        observers.add(observer);
    }

    public void reserveBook(String isbn, String patronId) {
        reservationQueueByIsbn.computeIfAbsent(isbn, key -> new ArrayDeque<>()).add(patronId);
    }

    public String popNextReservation(String isbn) {
        Queue<String> queue = reservationQueueByIsbn.get(isbn);
        if (queue == null || queue.isEmpty()) {
            return null;
        }
        String nextPatronId = queue.poll();
        if (queue.isEmpty()) {
            reservationQueueByIsbn.remove(isbn);
        }
        return nextPatronId;
    }

    public void notifyNextPatron(Book book) {
        String nextPatronId = popNextReservation(book.getIsbn());
        if (nextPatronId == null) {
            return;
        }
        Patron nextPatron = patronService.getPatron(nextPatronId);
        for (BookAvailabilityObserver observer : observers) {
            observer.onBookAvailable(book, nextPatron);
        }
    }
}
