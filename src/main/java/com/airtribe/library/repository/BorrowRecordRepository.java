package com.airtribe.library.repository;

import com.airtribe.library.model.BorrowRecord;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class BorrowRecordRepository {
    private final List<BorrowRecord> records = new ArrayList<>();

    public void save(BorrowRecord record) {
        records.add(record);
    }

    public Optional<BorrowRecord> findActiveByIsbn(String isbn) {
        return records.stream()
                .filter(r -> r.getIsbn().equals(isbn) && !r.isReturned())
                .max(Comparator.comparing(BorrowRecord::getCheckoutDate));
    }

    public List<BorrowRecord> findByPatronId(String patronId) {
        return records.stream()
                .filter(r -> r.getPatronId().equals(patronId))
                .collect(Collectors.toList());
    }
}
