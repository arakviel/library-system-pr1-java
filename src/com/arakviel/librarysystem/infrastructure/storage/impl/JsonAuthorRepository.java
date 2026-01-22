package com.arakviel.librarysystem.infrastructure.storage.impl;

import com.arakviel.librarysystem.domain.impl.Author;
import com.arakviel.librarysystem.infrastructure.storage.JsonFilePath;
import com.arakviel.librarysystem.infrastructure.storage.JsonRepository;
import com.arakviel.librarysystem.infrastructure.storage.contract.AuthorRepository;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;

class JsonAuthorRepository extends JsonRepository<Author> implements AuthorRepository {

    private static final Type LIST_TYPE = new TypeToken<List<Author>>() {}.getType();

    public JsonAuthorRepository() {
        super(JsonFilePath.AUTHORS.getPath(), LIST_TYPE);
    }
}
