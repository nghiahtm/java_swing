package org.example.interfaces;

import org.example.models.BookModel;
import org.example.models.DetailBookModel;

import java.util.List;

public interface IBook {
    boolean isSuccessAddBook(BookModel book);
    boolean editBook(BookModel book);
    boolean removeBook(int id);
    List<DetailBookModel> getBooks(String keyword);
    List<DetailBookModel> getBooks(String keyword, Integer genreId, Integer publisherId, Integer minPrice, Integer maxPrice);
    boolean isIsbnExist(String isbn, Integer excludeId);
}
