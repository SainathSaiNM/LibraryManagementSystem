
package com.library.strategy;

import java.util.List;
import com.library.model.Book;
import com.library.model.Patron;

public interface RecommendationStrategy {

    List<Book> recommend(Patron patron, List<Book> availableBooks);
}
