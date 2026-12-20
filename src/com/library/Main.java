
package com.library;

import java.util.List;
import java.util.logging.Logger;

import com.library.factory.BookFactory;
import com.library.model.Book;
import com.library.model.Patron;
import com.library.service.BookService;
import com.library.service.InventoryService;
import com.library.service.LendingService;
import com.library.service.PatronService;
import com.library.strategy.BorrowingHistoryRecommendation;
import com.library.strategy.RecommendationStrategy;

public class Main {

    private static final Logger logger =
            Logger.getLogger(Main.class.getName());

    public static void main(String[] args) {

        // Initialize services
        BookService bookService = new BookService();
        PatronService patronService = new PatronService();
        InventoryService inventoryService = new InventoryService();

        LendingService lendingService = new LendingService(
                inventoryService, bookService, patronService
        );

        // Create books using Factory Pattern
        Book book1 = BookFactory.createBook(
                "Clean Code", "Robert Martin", "101", 2008
        );

        Book book2 = BookFactory.createBook(
                "Java Basics", "James Gosling", "102", 2020
        );

        Book book3 = BookFactory.createBook(
                "Clean Architecture", "Robert Martin", "103", 2017
        );

        // Add books
        bookService.addBook(book1);
        bookService.addBook(book2);
        bookService.addBook(book3);

        // Register patron
        Patron patron = new Patron(
                1, "John", "john@gmail.com", "9876543210"
        );

        patronService.addPatron(patron);

        // Checkout book
        try {

            lendingService.checkoutBook(1, "101");

            logger.info("Book checkout successful.");

        } catch (Exception e) {

            logger.severe(e.getMessage());
        }

        // Display borrowing history
        System.out.println("\nBorrowing History:");

        patron.getBorrowingHistory().forEach(record ->
                System.out.println(
                        record.getBook().getTitle()
                        + " | Borrowed: "
                        + record.getBorrowDate()
                        + " | Returned: "
                        + record.getReturnDate()
                )
        );

        // Return book
        lendingService.returnBook(1, "101");

        System.out.println("\nBook returned successfully.");

        // Search book
        System.out.println("\nSearch Results:");

        List<Book> results = bookService.searchByAuthor("Robert Martin");

        results.forEach(book ->
                System.out.println(book.getTitle())
        );

        // Recommendations
        RecommendationStrategy strategy =
                new BorrowingHistoryRecommendation();

        List<Book> recommendations = strategy.recommend(
                patron, bookService.getAllBooks()
        );

        System.out.println("\nRecommended Books:");

        recommendations.forEach(book ->
                System.out.println(book.getTitle())
        );
    }
}
