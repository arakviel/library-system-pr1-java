package com.arakviel.librarysystem.infrastructure.storage.contract;

import com.arakviel.librarysystem.domain.impl.AudiobookShelf;
import com.arakviel.librarysystem.infrastructure.storage.Repository;
import java.util.List;
import java.util.UUID;

public interface AudiobookShelfRepository extends Repository<AudiobookShelf> {

    /**
     * Прикріпити аудіокнигу до полиці.
     * Якщо вже прикріплена - операція ідемпотентна.
     */
    void attach(UUID audiobookId, UUID shelfId);

    /**
     * Відкріпити аудіокнигу від полиці.
     * Якщо не прикріплена - нічого не робить.
     */
    void detach(UUID audiobookId, UUID shelfId);

    /**
     * Синхронізувати аудіокниги на полиці.
     * Видаляє всі існуючі зв'язки та створює нові для переданих ID.
     */
    void sync(UUID shelfId, List<UUID> audiobookIds);

    /**
     * Перемкнути стан: якщо аудіокнига на полиці - видалити, інакше - додати.
     */
    void toggle(UUID audiobookId, UUID shelfId);

    /**
     * Відкріпити аудіокнигу від усіх полиць.
     * Корисно перед видаленням аудіокниги.
     */
    void detachFromAllShelves(UUID audiobookId);

    /**
     * Очистити полицю (відкріпити всі аудіокниги).
     * Корисно перед видаленням полиці.
     */
    void clear(UUID shelfId);
}