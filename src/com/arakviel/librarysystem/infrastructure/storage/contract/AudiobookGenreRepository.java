package com.arakviel.librarysystem.infrastructure.storage.contract;

import com.arakviel.librarysystem.domain.impl.AudiobookGenre;
import com.arakviel.librarysystem.infrastructure.storage.Repository;
import java.util.List;
import java.util.UUID;

public interface AudiobookGenreRepository extends Repository<AudiobookGenre> {

    /**
     * Прикріпити жанр до аудіокниги.
     * Якщо вже прикріплений - операція ідемпотентна.
     */
    void attach(UUID audiobookId, UUID genreId);

    /**
     * Відкріпити жанр від аудіокниги.
     * Якщо не прикріплений - нічого не робить.
     */
    void detach(UUID audiobookId, UUID genreId);

    /**
     * Синхронізувати жанри аудіокниги.
     * Видаляє всі існуючі зв'язки та створює нові для переданих ID.
     */
    void sync(UUID audiobookId, List<UUID> genreIds);

    /**
     * Перемкнути стан: якщо жанр прикріплений - відкріпити, інакше - прикріпити.
     */
    void toggle(UUID audiobookId, UUID genreId);

    /**
     * Відкріпити жанр від усіх аудіокниг.
     * Корисно перед видаленням жанру або для перевірки чи можна видалити.
     */
    void detachFromAllAudiobooks(UUID genreId);

    /**
     * Очистити всі жанри аудіокниги.
     * Корисно перед видаленням аудіокниги.
     */
    void clear(UUID audiobookId);
}
