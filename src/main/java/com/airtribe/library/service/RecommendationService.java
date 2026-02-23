package com.airtribe.library.service;

import com.airtribe.library.model.Book;
import com.airtribe.library.model.Patron;
import com.airtribe.library.recommendation.RecommendationStrategy;

import java.util.List;

public class RecommendationService {
    private RecommendationStrategy recommendationStrategy;
    private final BookService bookService;
    private final PatronService patronService;
    private final LendingService lendingService;

    public RecommendationService(RecommendationStrategy recommendationStrategy,
                                 BookService bookService,
                                 PatronService patronService,
                                 LendingService lendingService) {
        this.recommendationStrategy = recommendationStrategy;
        this.bookService = bookService;
        this.patronService = patronService;
        this.lendingService = lendingService;
    }

    public void setRecommendationStrategy(RecommendationStrategy recommendationStrategy) {
        this.recommendationStrategy = recommendationStrategy;
    }

    public List<Book> recommend(String patronId, int limit) {
        Patron patron = patronService.getPatron(patronId);
        return recommendationStrategy.recommend(
                patron,
                bookService.findAll(),
                lendingService.borrowFrequencyByIsbn(),
                limit
        );
    }
}
