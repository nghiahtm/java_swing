package org.example.presentations.UserScreen;

import org.example.models.UserModel;
import org.example.usecase.UserUseCase;

import java.util.List;

public class UserController {
    private final UserUseCase useCase;

    public UserController() {
        useCase = new UserUseCase();
    }

    public List<UserModel> getUsers() {
        return useCase.getUsers();
    }

    public boolean isUsernameExist(String username, Integer excludeId) {
        return useCase.isUsernameExist(username, excludeId);
    }

    public boolean addUser(UserModel user) {
        return useCase.addUser(user);
    }

    public boolean editUser(UserModel user) {
        return useCase.editUser(user);
    }

    public boolean deleteUser(int id) {
        return useCase.deleteUser(id);
    }
}
