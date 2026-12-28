package org.example.usecase;

import org.example.db.BookDB;
import org.example.interfaces.IBook;
import org.example.models.BookModel;
import org.example.models.DetailBookModel;

import java.util.List;

public class BookUseCase implements IBook {
    private final BookDB db;

    public BookUseCase() {
        db = BookDB.getInstance();
    }

    @Override
    public boolean isSuccessAddBook(BookModel book) {
        return db.isAddSuccessBook(book);
    }

    @Override
    public boolean editBook(BookModel book) {
        return db.isEditSuccess(book);
    }

    @Override
    public boolean removeBook(int id) {
        return db.isRemoveBook(id);
    }

    @Override
    public List<DetailBookModel> getBooks(String keyword) {
        return db.getBook(keyword);
    }

    @Override
    public List<DetailBookModel> getBooks(String keyword, Integer genreId, Integer publisherId, Integer minPrice, Integer maxPrice) {
        return db.getBooks(keyword, genreId, publisherId, minPrice, maxPrice);
    }

    @Override
    public boolean isIsbnExist(String isbn, Integer excludeId) {
        return db.isIsbnExist(isbn, excludeId);
    }
}
