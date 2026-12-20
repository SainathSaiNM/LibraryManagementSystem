
package com.library.strategy;

import java.util.ArrayList;
import java.util.List;

import com.library.model.Book;
import com.library.model.BorrowRecord;
import com.library.model.Patron;

public class BorrowingHistoryRecommendation
        implements RecommendationStrategy {

    @Override
    public List<Book> recommend(Patron patron, List<Book> availableBooks) {

        List<Book> recommendations = new ArrayList<>();

        List<BorrowRecord> history = patron.getBorrowingHistory();

        for (Book availableBook : availableBooks) {

            for (BorrowRecord record : history) {

                if (availableBook.getAuthor().equalsIgnoreCase(
                        record.getBook().getAuthor())
                        && !availableBook.getIsbn().equals(
                                record.getBook().getIsbn())) {

                    recommendations.add(availableBook);
                    break;
                }
            }
        }

        return recommendations;
    }
}
