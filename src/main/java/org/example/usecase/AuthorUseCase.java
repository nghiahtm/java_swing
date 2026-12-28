package org.example.usecase;

import org.example.db.AuthorDB;
import org.example.interfaces.IAuthor;
import org.example.models.AuthorModel;

import java.util.List;

public class AuthorUseCase implements IAuthor {
    private final AuthorDB db;

    public AuthorUseCase() {
        db = AuthorDB.getInstance();
    }

    @Override
    public boolean isSuccessAddAuthor(AuthorModel author) {
        return db.isAddAuthorSuccess(author);
    }

    @Override
    public boolean isSuccessEditAuthor(AuthorModel author) {
        return db.isUpdateAuthor(author);
    }

    @Override
    public boolean isSuccessRemoveAuthor(int id) {
        if (db.isExistAuthorInBook(id)) {
            return false;
        }
        return db.isDeletedAuthor(id);
    }

    @Override
    public List<AuthorModel> getAuthors() {
        return db.getAuthors();
    }
}
