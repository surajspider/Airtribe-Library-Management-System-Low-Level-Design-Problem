package com.library.pattern.strategy;

import com.library.model.Book;
import java.util.List;
import java.util.stream.Collectors;

public class SearchByIsbn implements SearchStrategy {
    @Override
    public List<Book> search(List<Book> books, String query) {
        return books.stream()
                .filter(book -> book.getIsbn().replace("-", "").equals(query.replace("-", "")))
                .collect(Collectors.toList());
    }
}
