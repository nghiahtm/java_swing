package org.example.usecase;

import org.example.db.GenreDB;
import org.example.interfaces.IGenre;
import org.example.models.GenreModel;

import java.util.List;

public class GenreUseCase implements IGenre {
    private final GenreDB db;

    public GenreUseCase() {
        db = GenreDB.getInstance();
    }

    @Override
    public boolean isSuccessAddGenre(GenreModel genre) {
        return db.isAddGenre(genre);
    }

    @Override
    public boolean isSuccessEditGenre(GenreModel genre) {
        return db.isUpdateGenre(genre);
    }

    @Override
    public boolean isSuccessRemoveGenre(int id) {
        if (db.isExistInBookData(id)) {
            return false;
        }
        return db.isSuccessRemove(id);
    }

    @Override
    public List<GenreModel> getGenres() {
        return db.getGenres();
    }
}
