package com.airtribe.library.repository;

import com.airtribe.library.model.Patron;

import java.util.Collection;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class PatronRepository {
    private final Map<String, Patron> patronsById = new ConcurrentHashMap<>();

    public void save(Patron patron) {
        patronsById.put(patron.getPatronId(), patron);
    }

    public Optional<Patron> findById(String patronId) {
        return Optional.ofNullable(patronsById.get(patronId));
    }

    public Collection<Patron> findAll() {
        return patronsById.values();
    }
}
