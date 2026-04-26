package com.library.service;

import com.library.model.Book;
import com.library.model.Patron;
import com.library.pattern.strategy.RecommendationStrategy;
import com.library.repository.BookRepository;
import java.util.List;

public class RecommendationService {
    private final BookRepository bookRepository;
    private final RecommendationStrategy strategy;

    public RecommendationService(BookRepository bookRepository, RecommendationStrategy strategy) {
        this.bookRepository = bookRepository;
        this.strategy = strategy;
    }

    public List<Book> getRecommendations(Patron patron) {
        return strategy.recommend(patron, bookRepository.findAll());
    }
}
