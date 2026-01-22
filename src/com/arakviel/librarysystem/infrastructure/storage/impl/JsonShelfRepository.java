package com.arakviel.librarysystem.infrastructure.storage.impl;

import com.arakviel.librarysystem.domain.impl.Shelf;
import com.arakviel.librarysystem.infrastructure.storage.JsonFilePath;
import com.arakviel.librarysystem.infrastructure.storage.JsonRepository;
import com.arakviel.librarysystem.infrastructure.storage.contract.ShelfRepository;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import java.util.UUID;

class JsonShelfRepository extends JsonRepository<Shelf> implements ShelfRepository {

    private static final Type LIST_TYPE = new TypeToken<List<Shelf>>() {}.getType();

    public JsonShelfRepository() {
        super(JsonFilePath.SHELVES.getPath(), LIST_TYPE);
    }

    @Override
    public void deleteByUserId(UUID userId) {
        List<Shelf> entities = findAllInternal();
        List<Shelf> toKeep = entities.stream()
                .filter(shelf -> !shelf.getUserId().equals(userId))
                .toList();
        
        if (toKeep.size() < entities.size()) {
            invalidateCache();
            writeToFile(toKeep);
        }
    }
}
