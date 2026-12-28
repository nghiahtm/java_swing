package org.example.interfaces;

import org.example.models.UserModel;

import java.util.List;

public interface IUser {
    List<UserModel> getUsers();
    boolean isUsernameExist(String username, Integer excludeId);
    boolean addUser(UserModel user);
    boolean editUser(UserModel user);
    boolean deleteUser(int id);
}
