package com.arakviel.librarysystem.infrastructure.storage.impl;

import com.arakviel.librarysystem.domain.impl.Genre;
import com.arakviel.librarysystem.infrastructure.storage.JsonFilePath;
import com.arakviel.librarysystem.infrastructure.storage.JsonRepository;
import com.arakviel.librarysystem.infrastructure.storage.contract.GenreRepository;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;

class JsonGenreRepository extends JsonRepository<Genre> implements GenreRepository {

    private static final Type LIST_TYPE = new TypeToken<List<Genre>>() {}.getType();

    public JsonGenreRepository() {
        super(JsonFilePath.GENRES.getPath(), LIST_TYPE);
    }
}
