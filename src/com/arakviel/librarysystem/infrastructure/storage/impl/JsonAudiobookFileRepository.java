package com.arakviel.librarysystem.infrastructure.storage.impl;

import com.arakviel.librarysystem.domain.impl.AudiobookFile;
import com.arakviel.librarysystem.infrastructure.storage.JsonFilePath;
import com.arakviel.librarysystem.infrastructure.storage.JsonRepository;
import com.arakviel.librarysystem.infrastructure.storage.contract.AudiobookFileRepository;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;
import java.util.UUID;

class JsonAudiobookFileRepository extends JsonRepository<AudiobookFile> implements AudiobookFileRepository {

    private static final Type LIST_TYPE = new TypeToken<List<AudiobookFile>>() {}.getType();

    public JsonAudiobookFileRepository() {
        super(JsonFilePath.AUDIOBOOK_FILES.getPath(), LIST_TYPE);
    }

    @Override
    public void deleteByAudiobookId(UUID audiobookId) {
        List<AudiobookFile> entities = findAllInternal();
        List<AudiobookFile> toKeep = entities.stream()
                .filter(file -> !file.getAudiobookId().equals(audiobookId))
                .toList();
        
        if (toKeep.size() < entities.size()) {
            invalidateCache();
            writeToFile(toKeep);
        }
    }
}
