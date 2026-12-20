
package com.library.service;

import java.time.LocalDate;

import com.library.exception.LibraryException;
import com.library.model.Book;
import com.library.model.BorrowRecord;
import com.library.model.Patron;

public class LendingService {

    private InventoryService inventoryService;
    private BookService bookService;
    private PatronService patronService;

    private int recordCounter = 1;

    public LendingService(InventoryService inventoryService,
                          BookService bookService,
                          PatronService patronService) {

        this.inventoryService = inventoryService;
        this.bookService = bookService;
        this.patronService = patronService;
    }

    public BorrowRecord checkoutBook(int patronId, String isbn) {

        Patron patron = patronService.searchById(patronId);
        Book book = bookService.searchByIsbn(isbn);

        if (patron == null) {
            throw new LibraryException("Patron not found.");
        }

        if (book == null) {
            throw new LibraryException("Book not found.");
        }

        if (!inventoryService.isAvailable(book)) {
            throw new LibraryException("Book is already borrowed.");
        }

        BorrowRecord record = new BorrowRecord(
            recordCounter++, book, patron, LocalDate.now()
        );

        inventoryService.markAsBorrowed(book);
        patron.addBorrowingRecord(record);

        return record;
    }

    public void returnBook(int patronId, String isbn) {

        Patron patron = patronService.searchById(patronId);

        if (patron == null) {
            throw new LibraryException("Patron not found.");
        }

        for (BorrowRecord record : patron.getBorrowingHistory()) {

            if (record.getBook().getIsbn().equals(isbn)
                    && record.isActive()) {

                record.markBookAsReturned();
                inventoryService.markAsAvailable(record.getBook());

                return;
            }
        }

        throw new LibraryException("Active borrowing record not found.");
    }
}
