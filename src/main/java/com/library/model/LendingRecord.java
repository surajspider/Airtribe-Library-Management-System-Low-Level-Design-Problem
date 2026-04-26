package com.library.model;

import java.time.LocalDateTime;

public class LendingRecord {
    private final String recordId;
    private final Book book;
    private final Patron patron;
    private final LocalDateTime borrowDate;
    private LocalDateTime returnDate;

    public LendingRecord(String recordId, Book book, Patron patron, LocalDateTime borrowDate) {
        this.recordId = recordId;
        this.book = book;
        this.patron = patron;
        this.borrowDate = borrowDate;
    }

    public String getRecordId() {
        return recordId;
    }

    public Book getBook() {
        return book;
    }

    public Patron getPatron() {
        return patron;
    }

    public LocalDateTime getBorrowDate() {
        return borrowDate;
    }

    public LocalDateTime getReturnDate() {
        return returnDate;
    }

    public void setReturnDate(LocalDateTime returnDate) {
        this.returnDate = returnDate;
    }
}
