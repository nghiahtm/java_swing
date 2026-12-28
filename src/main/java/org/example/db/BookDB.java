package org.example.db;

import org.example.config.ConnectorDB;
import org.example.models.BookModel;
import org.example.models.DetailBookModel;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BookDB {
    private static BookDB instance;

    public static BookDB getInstance() {
        if (instance == null) {
            instance = new BookDB();
        }
        return instance;
    }

    public List<DetailBookModel> getBook(String keyword) {
        return getBooks(keyword, null, null, null, null);
    }

    public List<DetailBookModel> getBooks(String keyword, Integer genreId, Integer publisherId, Integer minPrice, Integer maxPrice) {
        List<DetailBookModel> books = new ArrayList<>();
        StringBuilder sql = new StringBuilder("SELECT * FROM detail_books WHERE 1=1");
        List<Object> params = new ArrayList<>();

        if (keyword != null && !keyword.trim().isEmpty()) {
            sql.append(" AND (book_name LIKE ? OR insb_code LIKE ?)");
            String pattern = "%" + keyword.trim() + "%";
            params.add(pattern);
            params.add(pattern);
        }
        if (genreId != null) {
            sql.append(" AND id_genre = ?");
            params.add(genreId);
        }
        if (publisherId != null) {
            sql.append(" AND id_publisher = ?");
            params.add(publisherId);
        }
        if (minPrice != null) {
            sql.append(" AND selling_price >= ?");
            params.add(minPrice);
        }
        if (maxPrice != null) {
            sql.append(" AND selling_price <= ?");
            params.add(maxPrice);
        }

        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) {
                ps.setObject(i + 1, params.get(i));
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    books.add(DetailBookModel.parseBookData(rs));
                }
            }
        } catch (SQLException exp) {
            exp.printStackTrace();
        }
        return books;
    }

    public boolean isAddSuccessBook(BookModel book) {
        String sql = "INSERT INTO books (title, name, selling_price, publish_year, id_author, id_genre, id_publisher, insb_code, quantity) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            ps.setString(1, book.title);
            ps.setString(2, book.name);
            ps.setInt(3, book.sellingPrice);
            ps.setInt(4, book.publishYear);
            ps.setInt(5, book.idAuthor);
            ps.setInt(6, book.idGenre);
            ps.setInt(7, book.idPublisher);
            ps.setString(8, book.isbn);
            ps.setInt(9, book.quantity);
            ps.executeUpdate();
            return true;
        } catch (SQLException exp) {
            exp.printStackTrace();
            return false;
        }
    }

    public boolean isRemoveBook(int id) {
        String sql = "DELETE FROM books WHERE id_book = ?";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException exp) {
            exp.printStackTrace();
            return false;
        }
    }

    public boolean isEditSuccess(BookModel bookModel) {
        String sql = "UPDATE books SET title=?, name=?, insb_code=?, id_publisher=?, selling_price=?, publish_year=?, id_author=?, id_genre=?, quantity=? WHERE id_book=?";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            ps.setString(1, bookModel.title);
            ps.setString(2, bookModel.name);
            ps.setString(3, bookModel.isbn);
            ps.setInt(4, bookModel.idPublisher);
            ps.setInt(5, bookModel.sellingPrice);
            ps.setInt(6, bookModel.publishYear);
            ps.setInt(7, bookModel.idAuthor);
            ps.setInt(8, bookModel.idGenre);
            ps.setInt(9, bookModel.quantity);
            ps.setInt(10, bookModel.idBook);
            ps.executeUpdate();
            return true;
        } catch (SQLException exp) {
            exp.printStackTrace();
            return false;
        }
    }

    public boolean isIsbnExist(String isbn, Integer excludeId) {
        String sql = excludeId != null
                ? "SELECT id_book FROM books WHERE insb_code = ? AND id_book <> ?"
                : "SELECT id_book FROM books WHERE insb_code = ?";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            ps.setString(1, isbn);
            if (excludeId != null) {
                ps.setInt(2, excludeId);
            }
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException exp) {
            exp.printStackTrace();
            return false;
        }
    }
}
