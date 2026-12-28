package org.example.db;

import org.example.config.ConnectorDB;
import org.example.models.UserModel;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserDB {
    private static UserDB instance;

    public static UserDB getInstance() {
        if (instance == null) {
            instance = new UserDB();
        }
        return instance;
    }

    public List<UserModel> getUsers() {
        List<UserModel> users = new ArrayList<>();
        String sql = "SELECT id, username, password, full_name, role FROM users ORDER BY id";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                users.add(new UserModel(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("full_name"),
                        rs.getString("role")));
            }
        } catch (SQLException exp) {
            exp.printStackTrace();
        }
        return users;
    }

    public boolean isUsernameExist(String username, Integer excludeId) {
        String sql = excludeId != null
                ? "SELECT id FROM users WHERE username = ? AND id <> ?"
                : "SELECT id FROM users WHERE username = ?";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            ps.setString(1, username);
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

    public boolean isAddUser(UserModel user) {
        String sql = "INSERT INTO users (username, password, full_name, role) VALUES (?, ?, ?, ?)";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            ps.setString(1, user.userName);
            ps.setString(2, user.password);
            ps.setString(3, user.fullName);
            ps.setString(4, user.role);
            ps.executeUpdate();
            return true;
        } catch (SQLException exp) {
            exp.printStackTrace();
            return false;
        }
    }

    public boolean isUpdateUser(UserModel user) {
        boolean updatePassword = user.password != null && !user.password.isEmpty();
        String sql = updatePassword
                ? "UPDATE users SET username = ?, password = ?, full_name = ?, role = ? WHERE id = ?"
                : "UPDATE users SET username = ?, full_name = ?, role = ? WHERE id = ?";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            if (updatePassword) {
                ps.setString(1, user.userName);
                ps.setString(2, user.password);
                ps.setString(3, user.fullName);
                ps.setString(4, user.role);
                ps.setInt(5, user.id);
            } else {
                ps.setString(1, user.userName);
                ps.setString(2, user.fullName);
                ps.setString(3, user.role);
                ps.setInt(4, user.id);
            }
            ps.executeUpdate();
            return true;
        } catch (SQLException exp) {
            exp.printStackTrace();
            return false;
        }
    }

    public boolean isDeleteUser(int id) {
        String sql = "DELETE FROM users WHERE id = ?";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            return true;
        } catch (SQLException exp) {
            exp.printStackTrace();
            return false;
        }
    }
}
