package org.example.models;

public class BookModel {
    final public String name;
    final public String isbn;
    final public String title;
    final public Integer publishYear;
    final public Integer idPublisher;
    final public Integer idGenre;
    final public Integer idAuthor;
    final public Integer idBook;
    final public Integer sellingPrice;
    final public Integer quantity;

    public BookModel(String name, String isbn, String title, Integer publishYear, Integer idPublisher, Integer idGenre, Integer idAuthor, Integer idBook, Integer sellingPrice, Integer quantity) {
        this.name = name;
        this.isbn = isbn;
        this.title = title;
        this.publishYear = publishYear;
        this.idPublisher = idPublisher;
        this.idGenre = idGenre;
        this.idAuthor = idAuthor;
        this.idBook = idBook;
        this.sellingPrice = sellingPrice;
        this.quantity = quantity;
    }
}
