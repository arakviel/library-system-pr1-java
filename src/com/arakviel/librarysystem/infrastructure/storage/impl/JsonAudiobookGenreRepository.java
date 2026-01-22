package com.arakviel.librarysystem.infrastructure.storage.impl;

import com.arakviel.librarysystem.domain.impl.AudiobookGenre;
import com.arakviel.librarysystem.infrastructure.storage.JsonFilePath;
import com.arakviel.librarysystem.infrastructure.storage.JsonRepository;
import com.arakviel.librarysystem.infrastructure.storage.contract.AudiobookGenreRepository;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

class JsonAudiobookGenreRepository extends JsonRepository<AudiobookGenre> implements AudiobookGenreRepository {

    private static final Type LIST_TYPE = new TypeToken<List<AudiobookGenre>>() {}.getType();

    public JsonAudiobookGenreRepository() {
        super(JsonFilePath.AUDIOBOOK_GENRES.getPath(), LIST_TYPE);
    }

    @Override
    public void attach(UUID audiobookId, UUID genreId) {
        List<AudiobookGenre> entities = findAllInternal();
        
        // Перевіряємо чи вже існує
        boolean exists = entities.stream()
                .anyMatch(ag -> ag.getAudiobookId().equals(audiobookId) && ag.getGenreId().equals(genreId));
        
        if (!exists) {
            save(new AudiobookGenre(audiobookId, genreId));
        }
    }

    @Override
    public void detach(UUID audiobookId, UUID genreId) {
        List<AudiobookGenre> entities = findAllInternal();
        List<AudiobookGenre> toKeep = entities.stream()
                .filter(ag -> !(ag.getAudiobookId().equals(audiobookId) && ag.getGenreId().equals(genreId)))
                .toList();
        
        if (toKeep.size() < entities.size()) {
            invalidateCache();
            writeToFile(toKeep);
        }
    }

    @Override
    public void sync(UUID audiobookId, List<UUID> genreIds) {
        List<AudiobookGenre> entities = findAllInternal();
        
        // Видаляємо всі існуючі зв'язки для цієї аудіокниги
        List<AudiobookGenre> withoutAudiobook = entities.stream()
                .filter(ag -> !ag.getAudiobookId().equals(audiobookId))
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
        
        // Додаємо нові зв'язки
        Set<UUID> uniqueGenreIds = new HashSet<>(genreIds);
        for (UUID genreId : uniqueGenreIds) {
            withoutAudiobook.add(new AudiobookGenre(audiobookId, genreId));
        }
        
        invalidateCache();
        writeToFile(withoutAudiobook);
    }

    @Override
    public void toggle(UUID audiobookId, UUID genreId) {
        List<AudiobookGenre> entities = findAllInternal();
        
        boolean exists = entities.stream()
                .anyMatch(ag -> ag.getAudiobookId().equals(audiobookId) && ag.getGenreId().equals(genreId));
        
        if (exists) {
            detach(audiobookId, genreId);
        } else {
            attach(audiobookId, genreId);
        }
    }

    @Override
    public void detachFromAllAudiobooks(UUID genreId) {
        List<AudiobookGenre> entities = findAllInternal();
        List<AudiobookGenre> toKeep = entities.stream()
                .filter(ag -> !ag.getGenreId().equals(genreId))
                .toList();
        
        if (toKeep.size() < entities.size()) {
            invalidateCache();
            writeToFile(toKeep);
        }
    }

    @Override
    public void clear(UUID audiobookId) {
        List<AudiobookGenre> entities = findAllInternal();
        List<AudiobookGenre> toKeep = entities.stream()
                .filter(ag -> !ag.getAudiobookId().equals(audiobookId))
                .toList();
        
        if (toKeep.size() < entities.size()) {
            invalidateCache();
            writeToFile(toKeep);
        }
    }
}
