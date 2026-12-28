package org.example.models;

public class UserModel {
    public final Integer id;
    public final String userName;
    public final String password;
    public final String fullName;
    public final String role;

    public UserModel(Integer id, String userName, String password, String fullName, String role) {
        this.id = id;
        this.userName = userName;
        this.password = password;
        this.fullName = fullName;
        this.role = role;
    }

    public UserModel(String userName, String fullName, String role) {
        this(null, userName, null, fullName, role);
    }

    public boolean isAdmin() {
        return "ADMIN".equals(role);
    }
}
