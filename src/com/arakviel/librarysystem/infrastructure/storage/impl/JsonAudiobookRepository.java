package com.arakviel.librarysystem.infrastructure.storage.impl;

import com.arakviel.librarysystem.domain.impl.Audiobook;
import com.arakviel.librarysystem.infrastructure.storage.JsonFilePath;
import com.arakviel.librarysystem.infrastructure.storage.JsonRepository;
import com.arakviel.librarysystem.infrastructure.storage.contract.AudiobookRepository;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import java.util.UUID;

class JsonAudiobookRepository extends JsonRepository<Audiobook> implements AudiobookRepository {

    private static final Type LIST_TYPE = new TypeToken<List<Audiobook>>() {}.getType();

    public JsonAudiobookRepository() {
        super(JsonFilePath.AUDIOBOOKS.getPath(), LIST_TYPE);
    }

    @Override
    public void deleteByAuthorId(UUID authorId) {
        List<Audiobook> entities = findAllInternal();
        List<Audiobook> toKeep = entities.stream()
                .filter(audiobook -> !audiobook.getAuthorId().equals(authorId))
                .toList();
        
        if (toKeep.size() < entities.size()) {
            invalidateCache();
            writeToFile(toKeep);
        }
    }
}
