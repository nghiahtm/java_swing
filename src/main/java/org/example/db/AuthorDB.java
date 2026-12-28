package org.example.db;

import org.example.config.ConnectorDB;
import org.example.models.AuthorModel;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class AuthorDB {
    private static AuthorDB instance;

    public static AuthorDB getInstance() {
        if (instance == null) {
            instance = new AuthorDB();
        }
        return instance;
    }

    public List<AuthorModel> getAuthors() {
        List<AuthorModel> authors = new ArrayList<>();
        String sql = "SELECT * FROM authors";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                authors.add(AuthorModel.parseAuthor(rs));
            }
        } catch (SQLException exp) {
            exp.printStackTrace();
        }
        return authors;
    }

    public boolean isAddAuthorSuccess(AuthorModel authorModel) {
        String sql = "INSERT INTO authors (name, date, title) VALUES (?, ?, ?)";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            ps.setString(1, authorModel.getName());
            if (authorModel.getDob() == null || authorModel.getDob().isEmpty()) {
                ps.setNull(2, Types.DATE);
            } else {
                ps.setDate(2, Date.valueOf(authorModel.getDob()));
            }
            ps.setString(3, authorModel.getTitle());
            ps.executeUpdate();
            return true;
        } catch (SQLException exp) {
            exp.printStackTrace();
            return false;
        }
    }

    public boolean isUpdateAuthor(AuthorModel author) {
        String sql = "UPDATE authors SET name = ?, date = ?, title = ? WHERE id_author = ?";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            ps.setString(1, author.getName());
            if (author.getDob() == null || author.getDob().isEmpty()) {
                ps.setNull(2, Types.DATE);
            } else {
                ps.setDate(2, Date.valueOf(author.getDob()));
            }
            ps.setString(3, author.getTitle());
            ps.setInt(4, author.getId());
            ps.executeUpdate();
            return true;
        } catch (SQLException exp) {
            exp.printStackTrace();
            return false;
        }
    }

    public boolean isDeletedAuthor(int id) {
        String sql = "DELETE FROM authors WHERE id_author = ?";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException exp) {
            exp.printStackTrace();
            return false;
        }
    }

    public boolean isExistAuthorInBook(int id) {
        String sql = "SELECT id_book FROM books WHERE id_author = ?";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException exp) {
            exp.printStackTrace();
            return false;
        }
    }
}
