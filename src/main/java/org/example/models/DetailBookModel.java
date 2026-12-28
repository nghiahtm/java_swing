package org.example.models;

import org.example.common.ConnectionString;

import java.sql.ResultSet;

public class DetailBookModel {
    private final String name;
    private final String bookTitle;
    private final PublisherModel publisher;
    private final AuthorModel authorModel;
    private final GenreModel genre;
    private final int sellPricing;
    private final int quantity;
    private final int yearPublish;
    private final Integer idBook;
    private final String isbn;

    public String getName() {
        return name;
    }

    public String getBookTitle() {
        return bookTitle;
    }

    public String getIsbn() {
        return isbn;
    }

    public PublisherModel getPublisher() {
        return publisher;
    }

    public AuthorModel getAuthorModel() {
        return authorModel;
    }

    public int getSellPricing() {
        return sellPricing;
    }

    public int getQuantity() {
        return quantity;
    }

    public GenreModel getGenre() {
        return genre;
    }

    public int getYearPublish() {
        return yearPublish;
    }

    public int getIDBook() {
        return idBook;
    }

    public DetailBookModel(
            String name,
            String title,
            int sellPricing,
            int quantity,
            String isbn,
            PublisherModel publisher,
            int yearPublish,
            GenreModel genre,
            AuthorModel authorModel,
            int idBook) {
        this.name = name;
        this.bookTitle = title;
        this.genre = genre;
        this.yearPublish = yearPublish;
        this.sellPricing = sellPricing;
        this.quantity = quantity;
        this.publisher = publisher;
        this.isbn = isbn;
        this.authorModel = authorModel;
        this.idBook = idBook;
    }

    public static DetailBookModel parseBookData(ResultSet rs) {
        int idBook = ConnectionString.parseIntMySQL(rs, "id_book");
        String name = ConnectionString.parseStringMySQL(rs, "book_name");
        String title = ConnectionString.parseStringMySQL(rs, "book_title");

        String authorName = ConnectionString.parseStringMySQL(rs, "author_name");
        int idAuthor = ConnectionString.parseIntMySQL(rs, "id_author");
        AuthorModel authorData = new AuthorModel(idAuthor, authorName == null ? "" : authorName);

        String genre = ConnectionString.parseStringMySQL(rs, "genre");
        int idGenre = ConnectionString.parseIntMySQL(rs, "id_genre");
        GenreModel genreData = new GenreModel(idGenre, genre == null ? "" : genre);

        String isbn = ConnectionString.parseStringMySQL(rs, "insb_code");

        String publisher = ConnectionString.parseStringMySQL(rs, "publisher");
        int idPublisher = ConnectionString.parseIntMySQL(rs, "id_publisher");
        PublisherModel publisherData = new PublisherModel(idPublisher, publisher == null ? "" : publisher);

        int sellPrice = ConnectionString.parseIntMySQL(rs, "selling_price");
        int quantity = ConnectionString.parseIntMySQL(rs, "quantity");
        int publishYear = ConnectionString.parseIntMySQL(rs, "publish_year");

        return new DetailBookModel(
                name == null ? "" : name,
                title == null ? "" : title,
                sellPrice,
                quantity,
                isbn == null ? "" : isbn,
                publisherData,
                publishYear,
                genreData,
                authorData,
                idBook);
    }
}
