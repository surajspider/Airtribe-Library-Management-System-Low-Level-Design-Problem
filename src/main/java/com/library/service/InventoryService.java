package com.library.service;

import com.library.model.Book;
import com.library.model.Branch;
import com.library.pattern.strategy.SearchStrategy;
import com.library.repository.BookRepository;
import java.util.List;

public class InventoryService {
    private final BookRepository bookRepository;

    public InventoryService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    public void addBook(Book book) {
        bookRepository.save(book);
    }

    public void removeBook(String isbn) {
        bookRepository.delete(isbn);
    }

    public void transferBook(String isbn, Branch newBranch) {
        bookRepository.findById(isbn).ifPresent(book -> {
            book.setCurrentBranch(newBranch);
            bookRepository.save(book);
        });
    }

    public List<Book> searchBooks(SearchStrategy strategy, String query) {
        return strategy.search(bookRepository.findAll(), query);
    }

    public List<Book> getAllAvailableBooks() {
        return bookRepository.findAll().stream()
                .filter(Book::isAvailable)
                .toList();
    }
}
