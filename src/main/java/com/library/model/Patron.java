package com.library.model;

import com.library.pattern.observer.Observer;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.logging.Logger;

public class Patron implements Observer {
    private static final Logger logger = Logger.getLogger(Patron.class.getName());
    
    private final String id;
    private String name;
    private String contactInfo;
    private final List<Book> borrowingHistory;
    private final List<Book> currentBorrowedBooks;

    public Patron(String id, String name, String contactInfo) {
        this.id = id;
        this.name = name;
        this.contactInfo = contactInfo;
        this.borrowingHistory = new ArrayList<>();
        this.currentBorrowedBooks = new ArrayList<>();
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getContactInfo() {
        return contactInfo;
    }

    public void setContactInfo(String contactInfo) {
        this.contactInfo = contactInfo;
    }

    public List<Book> getBorrowingHistory() {
        return borrowingHistory;
    }

    public List<Book> getCurrentBorrowedBooks() {
        return currentBorrowedBooks;
    }

    public void addBorrowedBook(Book book) {
        currentBorrowedBooks.add(book);
        borrowingHistory.add(book);
    }

    public void removeBorrowedBook(Book book) {
        currentBorrowedBooks.remove(book);
    }

    @Override
    public void update(String message) {
        logger.info("Notification for Patron '" + name + "' (ID: " + id + "): " + message);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Patron patron = (Patron) o;
        return Objects.equals(id, patron.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Patron{" +
                "id='" + id + '\'' +
                ", name='" + name + '\'' +
                '}';
    }
}
