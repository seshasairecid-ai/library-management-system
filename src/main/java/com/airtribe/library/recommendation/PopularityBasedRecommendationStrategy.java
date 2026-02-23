package com.airtribe.library.recommendation;

import com.airtribe.library.model.Book;
import com.airtribe.library.model.Patron;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class PopularityBasedRecommendationStrategy implements RecommendationStrategy {
    @Override
    public List<Book> recommend(Patron patron, Collection<Book> allBooks, Map<String, Integer> borrowFrequencyByIsbn, int limit) {
        Set<String> history = Set.copyOf(patron.getBorrowingHistory());
        return allBooks.stream()
                .filter(book -> !history.contains(book.getIsbn()))
                .sorted(Comparator.comparingInt((Book b) -> borrowFrequencyByIsbn.getOrDefault(b.getIsbn(), 0)).reversed()
                        .thenComparing(Book::getTitle))
                .limit(limit)
                .collect(Collectors.toList());
    }
}
