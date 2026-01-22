package com.arakviel.librarysystem.domain.specification;

import com.arakviel.librarysystem.domain.impl.AudiobookShelf;
import java.util.UUID;

/**
 * Фабрика специфікацій для зв'язків аудіокниг та полиць.
 * Надає статичні методи для створення типових умов пошуку.
 */
public final class AudiobookShelfSpecifications {

    private AudiobookShelfSpecifications() {
        // Приватний конструктор — це утилітний клас
    }

    /**
     * Всі полиці для конкретної аудіокниги.
     */
    public static Specification<AudiobookShelf> byAudiobookId(UUID audiobookId) {
        return relation -> relation.getAudiobookId() != null 
                && relation.getAudiobookId().equals(audiobookId);
    }

    /**
     * Всі аудіокниги на конкретній полиці.
     */
    public static Specification<AudiobookShelf> byShelfId(UUID shelfId) {
        return relation -> relation.getShelfId() != null 
                && relation.getShelfId().equals(shelfId);
    }

    /**
     * Конкретний зв'язок: аудіокнига + полиця.
     */
    public static Specification<AudiobookShelf> byAudiobookAndShelf(UUID audiobookId, UUID shelfId) {
        return byAudiobookId(audiobookId).and(byShelfId(shelfId));
    }

    /**
     * Всі зв'язки (порожня специфікація).
     */
    public static Specification<AudiobookShelf> all() {
        return relation -> true;
    }

    /**
     * Жодного зв'язку (завжди false).
     */
    public static Specification<AudiobookShelf> none() {
        return relation -> false;
    }
}
