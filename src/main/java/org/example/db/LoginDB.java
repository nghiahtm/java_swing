package org.example.db;

import org.example.config.ConnectorDB;
import org.example.models.Authorization;
import org.example.models.UserModel;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class LoginDB {
    private static LoginDB instance;

    public static LoginDB getInstance() {
        if (instance == null) {
            instance = new LoginDB();
        }
        return instance;
    }

    public UserModel getUser(Authorization auth) {
        String sql = "SELECT id, username, full_name, role FROM users WHERE username = ? AND password = ?";
        try (PreparedStatement ps = ConnectorDB.connection.prepareStatement(sql)) {
            ps.setString(1, auth.userName);
            ps.setString(2, auth.password);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new UserModel(
                            rs.getInt("id"),
                            rs.getString("username"),
                            null,
                            rs.getString("full_name"),
                            rs.getString("role"));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
