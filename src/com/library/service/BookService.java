package com.library.service;

import java.util.ArrayList;
import java.util.List;

import com.library.model.Book;

public class BookService {
    private List<Book> books;
    //constructor
    public BookService() {
    	this.books = new ArrayList<>();
       }
    //add book
    public void addBook(Book book) {
    	books.add(book);
    	System.out.println("Book added successfully: " + book.getTitle());
    }
 // Remove book using ISBN
    public boolean removeBook(String isbn) {

        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                books.remove(book);
                System.out.println("Book removed successfully.");
                return true;
            }
        }

        System.out.println("Book not found.");
        return false;
    }

    // Update book details
    public boolean updateBook(String isbn, String newTitle, String newAuthor, int newYear) {

        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {

                book.setTitle(newTitle);
                book.setAuthor(newAuthor);
                book.setPublicationYear(newYear);

                System.out.println("Book updated successfully.");
                return true;
            }
        }

        System.out.println("Book not found.");
        return false;
    }

    // Search book by title
    public List<Book> searchByTitle(String title) {

        List<Book> result = new ArrayList<>();

        for (Book book : books) {
            if (book.getTitle().equalsIgnoreCase(title)) {
                result.add(book);
            }
        }

        return result;
    }

    // Search book by author
    public List<Book> searchByAuthor(String author) {

        List<Book> result = new ArrayList<>();

        for (Book book : books) {
            if (book.getAuthor().equalsIgnoreCase(author)) {
                result.add(book);
            }
        }

        return result;
    }

    // Search book by ISBN
    public Book searchByIsbn(String isbn) {

        for (Book book : books) {
            if (book.getIsbn().equals(isbn)) {
                return book;
            }
        }

        return null;
    }

    // Display all books
    public List<Book> getAllBooks() {
        return new ArrayList<>(books);
    }
}
