package com.library.pattern.factory;

import com.library.model.Book;
import com.library.model.Branch;

public class BookFactory {
    public static Book createBook(String isbn, String title, String author, int year, String genre, Branch branch) {
        return new Book(isbn, title, author, year, genre, branch);
    }
}
