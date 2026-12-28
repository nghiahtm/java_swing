package org.example.db;

import org.example.config.ConnectorDB;
import org.example.models.PublisherModel;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PublisherDB {
    private static PublisherDB instance;

    public static PublisherDB getInstance() {
        if (instance == null) {
            instance = new PublisherDB();
        }
        return instance;
    }

    public List<PublisherModel> getPublishers(String keyword) {
        List<PublisherModel> publishers = new ArrayList<>();
        boolean hasKeyword = keyword != null && !keyword.trim().isEmpty();
        String sql = hasKeyword
                ? "SELECT * FROM publishers WHERE name LIKE ?"
                : "SELECT * FROM publishers";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            if (hasKeyword) {
                ps.setString(1, "%" + keyword.trim() + "%");
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    publishers.add(PublisherModel.parsePublisher(rs));
                }
            }
        } catch (SQLException exp) {
            exp.printStackTrace();
        }
        return publishers;
    }

    public boolean isUpdatePublisher(PublisherModel publisher) {
        String sql = "UPDATE publishers SET name = ? WHERE id = ?";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            ps.setString(1, publisher.name);
            ps.setInt(2, publisher.id);
            ps.executeUpdate();
            return true;
        } catch (SQLException exp) {
            exp.printStackTrace();
            return false;
        }
    }

    public boolean isAddPublisher(PublisherModel publisher) {
        String sql = "INSERT INTO publishers (name) VALUES (?)";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            ps.setString(1, publisher.name);
            ps.executeUpdate();
            return true;
        } catch (SQLException exp) {
            exp.printStackTrace();
            return false;
        }
    }

    public boolean isDeletedPublisher(int id) {
        String sql = "DELETE FROM publishers WHERE id = ?";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException exp) {
            exp.printStackTrace();
            return false;
        }
    }

    public boolean isExistPublisherInBook(int id) {
        String sql = "SELECT id_book FROM books WHERE id_publisher = ?";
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
