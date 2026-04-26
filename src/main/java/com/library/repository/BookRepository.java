package com.library.repository;

import com.library.model.Book;
import java.util.List;

public interface BookRepository extends Repository<Book, String> {
    List<Book> findByTitle(String title);
    List<Book> findByAuthor(String author);
    List<Book> findByBranch(String branchId);
}
