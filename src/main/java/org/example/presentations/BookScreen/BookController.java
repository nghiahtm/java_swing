package org.example.presentations.BookScreen;

import org.example.models.AuthorModel;
import org.example.models.BookModel;
import org.example.models.DetailBookModel;
import org.example.models.GenreModel;
import org.example.models.PublisherModel;
import org.example.usecase.AuthorUseCase;
import org.example.usecase.BookUseCase;
import org.example.usecase.GenreUseCase;
import org.example.usecase.PublisherUseCase;

import java.util.List;

public class BookController {
    private final BookUseCase bookUseCase;
    private final AuthorUseCase authorUseCase;
    private final PublisherUseCase publisherUseCase;
    private final GenreUseCase genreUseCase;

    public BookController() {
        bookUseCase = new BookUseCase();
        authorUseCase = new AuthorUseCase();
        publisherUseCase = new PublisherUseCase();
        genreUseCase = new GenreUseCase();
    }

    public List<DetailBookModel> getBooks(String keyword) {
        return bookUseCase.getBooks(keyword);
    }

    public List<DetailBookModel> getBooks(String keyword, Integer genreId, Integer publisherId, Integer minPrice, Integer maxPrice) {
        return bookUseCase.getBooks(keyword, genreId, publisherId, minPrice, maxPrice);
    }

    public List<AuthorModel> getAuthors() {
        return authorUseCase.getAuthors();
    }

    public List<PublisherModel> getPublishers() {
        return publisherUseCase.getPublishers("");
    }

    public List<GenreModel> getGenres() {
        return genreUseCase.getGenres();
    }

    public boolean addBook(BookModel book) {
        return bookUseCase.isSuccessAddBook(book);
    }

    public boolean editBook(BookModel book) {
        return bookUseCase.editBook(book);
    }

    public boolean removeBook(int id) {
        return bookUseCase.removeBook(id);
    }

    public boolean isIsbnExist(String isbn, Integer excludeId) {
        return bookUseCase.isIsbnExist(isbn, excludeId);
    }
}
