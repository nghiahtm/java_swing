package org.example.usecase;

import org.example.db.UserDB;
import org.example.interfaces.IUser;
import org.example.models.UserModel;

import java.util.List;

public class UserUseCase implements IUser {
    private final UserDB db;

    public UserUseCase() {
        db = UserDB.getInstance();
    }

    @Override
    public List<UserModel> getUsers() {
        return db.getUsers();
    }

    @Override
    public boolean isUsernameExist(String username, Integer excludeId) {
        return db.isUsernameExist(username, excludeId);
    }

    @Override
    public boolean addUser(UserModel user) {
        return db.isAddUser(user);
    }

    @Override
    public boolean editUser(UserModel user) {
        return db.isUpdateUser(user);
    }

    @Override
    public boolean deleteUser(int id) {
        return db.isDeleteUser(id);
    }
}
