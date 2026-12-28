package org.example.presentations.GenreScreen;

import org.example.models.GenreModel;
import org.example.usecase.GenreUseCase;

import java.util.List;

public class GenreController {
    private final GenreUseCase genreUseCase;

    public GenreController() {
        genreUseCase = new GenreUseCase();
    }

    public List<GenreModel> getGenres() {
        return genreUseCase.getGenres();
    }

    public boolean isSuccessRemove(int id) {
        return genreUseCase.isSuccessRemoveGenre(id);
    }

    public boolean isSuccessAdd(GenreModel genreModel) {
        return genreUseCase.isSuccessAddGenre(genreModel);
    }

    public boolean isSuccessEdit(GenreModel genreModel) {
        return genreUseCase.isSuccessEditGenre(genreModel);
    }
}
