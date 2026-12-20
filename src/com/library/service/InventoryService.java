
package com.library.service;

import java.util.HashSet;
import java.util.Set;

import com.library.model.Book;

public class InventoryService {

    private Set<String> borrowedBooks;

    public InventoryService() {
        this.borrowedBooks = new HashSet<>();
    }

    public boolean isAvailable(Book book) {
        return !borrowedBooks.contains(book.getIsbn());
    }

    public void markAsBorrowed(Book book) {
        borrowedBooks.add(book.getIsbn());
    }

    public void markAsAvailable(Book book) {
        borrowedBooks.remove(book.getIsbn());
    }

    public Set<String> getBorrowedBooks() {
        return new HashSet<>(borrowedBooks);
    }
}
