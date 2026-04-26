package com.library.pattern.strategy;

import com.library.model.Book;
import com.library.model.Patron;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class BorrowingHistoryRecommendationStrategy implements RecommendationStrategy {
    @Override
    public List<Book> recommend(Patron patron, List<Book> allBooks) {
        List<Book> history = patron.getBorrowingHistory();
        if (history.isEmpty()) {
            return allBooks.stream().filter(Book::isAvailable).limit(5).collect(Collectors.toList());
        }

        // Recommend based on most borrowed genres
        Set<String> preferredGenres = history.stream()
                .map(Book::getGenre)
                .collect(Collectors.toSet());

        return allBooks.stream()
                .filter(Book::isAvailable)
                .filter(book -> preferredGenres.contains(book.getGenre()))
                .filter(book -> !history.contains(book))
                .limit(5)
                .collect(Collectors.toList());
    }
}
