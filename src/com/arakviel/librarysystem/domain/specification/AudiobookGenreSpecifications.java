package com.arakviel.librarysystem.domain.specification;

import com.arakviel.librarysystem.domain.impl.AudiobookGenre;
import java.util.UUID;

/**
 * Фабрика специфікацій для зв'язків аудіокниг та жанрів.
 * Надає статичні методи для створення типових умов пошуку.
 */
public final class AudiobookGenreSpecifications {

    private AudiobookGenreSpecifications() {
        // Приватний конструктор — це утилітний клас
    }

    /**
     * Всі жанри для конкретної аудіокниги.
     */
    public static Specification<AudiobookGenre> byAudiobookId(UUID audiobookId) {
        return relation -> relation.getAudiobookId() != null 
                && relation.getAudiobookId().equals(audiobookId);
    }

    /**
     * Всі аудіокниги конкретного жанру.
     */
    public static Specification<AudiobookGenre> byGenreId(UUID genreId) {
        return relation -> relation.getGenreId() != null 
                && relation.getGenreId().equals(genreId);
    }

    /**
     * Конкретний зв'язок: аудіокнига + жанр.
     */
    public static Specification<AudiobookGenre> byAudiobookAndGenre(UUID audiobookId, UUID genreId) {
        return byAudiobookId(audiobookId).and(byGenreId(genreId));
    }

    /**
     * Всі зв'язки (порожня специфікація).
     */
    public static Specification<AudiobookGenre> all() {
        return relation -> true;
    }

    /**
     * Жодного зв'язку (завжди false).
     */
    public static Specification<AudiobookGenre> none() {
        return relation -> false;
    }
}
