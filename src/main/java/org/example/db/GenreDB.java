package org.example.db;

import org.example.config.ConnectorDB;
import org.example.models.GenreModel;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class GenreDB {
    private static GenreDB instance;

    public static GenreDB getInstance() {
        if (instance == null) {
            instance = new GenreDB();
        }
        return instance;
    }

    public List<GenreModel> getGenres() {
        List<GenreModel> genres = new ArrayList<>();
        String sql = "SELECT * FROM genres";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                genres.add(GenreModel.parseGenre(rs));
            }
        } catch (SQLException exp) {
            exp.printStackTrace();
        }
        return genres;
    }

    public boolean isExistInBookData(int id) {
        String sql = "SELECT id_book FROM books WHERE id_genre = ?";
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

    public boolean isSuccessRemove(int id) {
        String sql = "DELETE FROM genres WHERE id_genre = ?";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException exp) {
            exp.printStackTrace();
            return false;
        }
    }

    public boolean isUpdateGenre(GenreModel genre) {
        String sql = "UPDATE genres SET name = ? WHERE id_genre = ?";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            ps.setString(1, genre.name);
            ps.setInt(2, genre.id);
            ps.executeUpdate();
            return true;
        } catch (SQLException exp) {
            exp.printStackTrace();
            return false;
        }
    }

    public boolean isAddGenre(GenreModel genreModel) {
        String sql = "INSERT INTO genres (name) VALUES (?)";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            ps.setString(1, genreModel.name);
            ps.executeUpdate();
            return true;
        } catch (SQLException exp) {
            exp.printStackTrace();
            return false;
        }
    }
}
