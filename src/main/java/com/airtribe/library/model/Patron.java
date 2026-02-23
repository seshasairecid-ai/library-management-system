package com.airtribe.library.model;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class Patron {
    private final String patronId;
    private String name;
    private String email;
    private final Set<String> preferredAuthors = new HashSet<>();
    private final List<String> borrowingHistory = new ArrayList<>();

    public Patron(String patronId, String name, String email) {
        this.patronId = patronId;
        this.name = name;
        this.email = email;
    }

    public String getPatronId() { return patronId; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }

    public void setEmail(String email) { this.email = email; }

    public Set<String> getPreferredAuthors() { return preferredAuthors; }

    public List<String> getBorrowingHistory() { return borrowingHistory; }

    public void addBorrowedBook(String isbn) { borrowingHistory.add(isbn); }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Patron patron)) return false;
        return Objects.equals(patronId, patron.patronId);
    }

    @Override
    public int hashCode() { return Objects.hash(patronId); }
}
