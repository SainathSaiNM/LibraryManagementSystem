package com.library.model;

import java.time.LocalDate;

public class BorrowRecord {
	private int recordId;
    private Book book;
    private Patron patron;
    private LocalDate borrowDate;
    private LocalDate returnDate;
    
	public BorrowRecord(int recordId, Book book, Patron patron, LocalDate borrowDate) {
	
		this.recordId = recordId;
		this.book = book;
		this.patron = patron;
		this.borrowDate = borrowDate;
		this.returnDate = returnDate;
	}

	public int getRecordId() {
		return recordId;
	}

	public Book getBook() {
		return book;
	}

	public Patron getPatron() {
		return patron;
	}

	public LocalDate getBorrowDate() {
		return borrowDate;
	}

	public LocalDate getReturnDate() {
		return returnDate;
	}
    
	// Mark book as returned
	public void markBookAsReturned() {
		this.returnDate = LocalDate.now();
	}
	// Check whether the book is currently borrowed
	public boolean isActive() {
		return returnDate == null;
	}
	
    
    
    
}
