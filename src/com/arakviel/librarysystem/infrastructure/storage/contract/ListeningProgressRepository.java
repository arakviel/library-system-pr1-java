package com.arakviel.librarysystem.infrastructure.storage.contract;

import com.arakviel.librarysystem.domain.impl.ListeningProgress;
import com.arakviel.librarysystem.infrastructure.storage.Repository;
import java.time.LocalDateTime;
import java.util.UUID;

public interface ListeningProgressRepository extends Repository<ListeningProgress> {

    /**
     * Оновити позицію прослуховування (upsert operation).
     * Якщо запису немає - створює новий, якщо є - оновлює позицію та lastListened.
     */
    void updatePosition(UUID userId, UUID audiobookId, int position);

    /**
     * Оновити позицію та час останнього прослуховування.
     */
    void updatePosition(UUID userId, UUID audiobookId, int position, LocalDateTime lastListened);

    /**
     * Скинути прогрес до початку (позиція = 0).
     */
    void reset(UUID userId, UUID audiobookId);

    /**
     * Видалити весь прогрес користувача.
     * Корисно при видаленні користувача (cascade).
     */
    void deleteByUserId(UUID userId);

    /**
     * Видалити весь прогрес аудіокниги.
     * Корисно при видаленні аудіокниги (cascade).
     */
    void deleteByAudiobookId(UUID audiobookId);
}