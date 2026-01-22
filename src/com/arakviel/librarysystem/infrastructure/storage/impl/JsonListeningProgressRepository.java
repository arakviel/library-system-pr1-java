package com.arakviel.librarysystem.infrastructure.storage.impl;

import com.arakviel.librarysystem.domain.impl.ListeningProgress;
import com.arakviel.librarysystem.infrastructure.storage.JsonFilePath;
import com.arakviel.librarysystem.infrastructure.storage.JsonRepository;
import com.arakviel.librarysystem.infrastructure.storage.contract.ListeningProgressRepository;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

class JsonListeningProgressRepository extends JsonRepository<ListeningProgress> implements ListeningProgressRepository {

    private static final Type LIST_TYPE = new TypeToken<List<ListeningProgress>>() {}.getType();

    public JsonListeningProgressRepository() {
        super(JsonFilePath.LISTENING_PROGRESS.getPath(), LIST_TYPE);
    }

    @Override
    public void updatePosition(UUID userId, UUID audiobookId, int position) {
        updatePosition(userId, audiobookId, position, LocalDateTime.now());
    }

    @Override
    public void updatePosition(UUID userId, UUID audiobookId, int position, LocalDateTime lastListened) {
        List<ListeningProgress> entities = findAllInternal();
        
        // Шукаємо існуючий прогрес
        Optional<ListeningProgress> existing = entities.stream()
                .filter(p -> p.getUserId().equals(userId) && p.getAudiobookId().equals(audiobookId))
                .findFirst();
        
        if (existing.isPresent()) {
            // Оновлюємо існуючий
            ListeningProgress progress = existing.get();
            progress.setPosition(position);
            progress.setLastListened(lastListened);
            save(progress);
        } else {
            // Створюємо новий
            ListeningProgress newProgress = new ListeningProgress(userId, audiobookId, position, lastListened);
            save(newProgress);
        }
    }

    @Override
    public void reset(UUID userId, UUID audiobookId) {
        updatePosition(userId, audiobookId, 0);
    }

    @Override
    public void deleteByUserId(UUID userId) {
        List<ListeningProgress> entities = findAllInternal();
        List<ListeningProgress> toKeep = entities.stream()
                .filter(progress -> !progress.getUserId().equals(userId))
                .toList();
        
        if (toKeep.size() < entities.size()) {
            invalidateCache();
            writeToFile(toKeep);
        }
    }

    @Override
    public void deleteByAudiobookId(UUID audiobookId) {
        List<ListeningProgress> entities = findAllInternal();
        List<ListeningProgress> toKeep = entities.stream()
                .filter(progress -> !progress.getAudiobookId().equals(audiobookId))
                .toList();
        
        if (toKeep.size() < entities.size()) {
            invalidateCache();
            writeToFile(toKeep);
        }
    }
}
