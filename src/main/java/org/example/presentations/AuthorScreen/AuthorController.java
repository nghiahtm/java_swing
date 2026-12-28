package org.example.presentations.AuthorScreen;

import org.example.models.AuthorModel;
import org.example.usecase.AuthorUseCase;

import java.util.List;

public class AuthorController {
    private final AuthorUseCase useCase;

    public AuthorController() {
        useCase = new AuthorUseCase();
    }

    public List<AuthorModel> getAuthors() {
        return useCase.getAuthors();
    }

    public boolean isSuccessAdd(AuthorModel authorModel) {
        return useCase.isSuccessAddAuthor(authorModel);
    }

    public boolean isRemoveAuthor(int id) {
        return useCase.isSuccessRemoveAuthor(id);
    }

    public boolean isSuccessEdit(AuthorModel authorModel) {
        return useCase.isSuccessEditAuthor(authorModel);
    }
}
