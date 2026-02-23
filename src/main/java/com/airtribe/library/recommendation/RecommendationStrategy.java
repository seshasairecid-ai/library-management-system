package com.airtribe.library.recommendation;

import com.airtribe.library.model.Book;
import com.airtribe.library.model.Patron;

import java.util.Collection;
import java.util.List;
import java.util.Map;

public interface RecommendationStrategy {
    List<Book> recommend(Patron patron, Collection<Book> allBooks, Map<String, Integer> borrowFrequencyByIsbn, int limit);
}
