package com.arakviel.librarysystem.infrastructure.storage.impl;

import com.arakviel.librarysystem.domain.impl.AudiobookShelf;
import com.arakviel.librarysystem.infrastructure.storage.JsonFilePath;
import com.arakviel.librarysystem.infrastructure.storage.JsonRepository;
import com.arakviel.librarysystem.infrastructure.storage.contract.AudiobookShelfRepository;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

class JsonAudiobookShelfRepository extends JsonRepository<AudiobookShelf> implements AudiobookShelfRepository {

    private static final Type LIST_TYPE = new TypeToken<List<AudiobookShelf>>() {}.getType();

    public JsonAudiobookShelfRepository() {
        super(JsonFilePath.AUDIOBOOK_SHELVES.getPath(), LIST_TYPE);
    }

    @Override
    public void attach(UUID audiobookId, UUID shelfId) {
        List<AudiobookShelf> entities = findAllInternal();
        
        // Перевіряємо чи вже існує
        boolean exists = entities.stream()
                .anyMatch(as -> as.getAudiobookId().equals(audiobookId) && as.getShelfId().equals(shelfId));
        
        if (!exists) {
            save(new AudiobookShelf(audiobookId, shelfId));
        }
    }

    @Override
    public void detach(UUID audiobookId, UUID shelfId) {
        List<AudiobookShelf> entities = findAllInternal();
        List<AudiobookShelf> toKeep = entities.stream()
                .filter(as -> !(as.getAudiobookId().equals(audiobookId) && as.getShelfId().equals(shelfId)))
                .toList();
        
        if (toKeep.size() < entities.size()) {
            invalidateCache();
            writeToFile(toKeep);
        }
    }

    @Override
    public void sync(UUID shelfId, List<UUID> audiobookIds) {
        List<AudiobookShelf> entities = findAllInternal();
        
        // Видаляємо всі існуючі зв'язки для цієї полиці
        List<AudiobookShelf> withoutShelf = entities.stream()
                .filter(as -> !as.getShelfId().equals(shelfId))
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
        
        // Додаємо нові зв'язки
        Set<UUID> uniqueAudiobookIds = new HashSet<>(audiobookIds);
        for (UUID audiobookId : uniqueAudiobookIds) {
            withoutShelf.add(new AudiobookShelf(audiobookId, shelfId));
        }
        
        invalidateCache();
        writeToFile(withoutShelf);
    }

    @Override
    public void toggle(UUID audiobookId, UUID shelfId) {
        List<AudiobookShelf> entities = findAllInternal();
        
        boolean exists = entities.stream()
                .anyMatch(as -> as.getAudiobookId().equals(audiobookId) && as.getShelfId().equals(shelfId));
        
        if (exists) {
            detach(audiobookId, shelfId);
        } else {
            attach(audiobookId, shelfId);
        }
    }

    @Override
    public void detachFromAllShelves(UUID audiobookId) {
        List<AudiobookShelf> entities = findAllInternal();
        List<AudiobookShelf> toKeep = entities.stream()
                .filter(as -> !as.getAudiobookId().equals(audiobookId))
                .toList();
        
        if (toKeep.size() < entities.size()) {
            invalidateCache();
            writeToFile(toKeep);
        }
    }

    @Override
    public void clear(UUID shelfId) {
        List<AudiobookShelf> entities = findAllInternal();
        List<AudiobookShelf> toKeep = entities.stream()
                .filter(as -> !as.getShelfId().equals(shelfId))
                .toList();
        
        if (toKeep.size() < entities.size()) {
            invalidateCache();
            writeToFile(toKeep);
        }
    }
}
