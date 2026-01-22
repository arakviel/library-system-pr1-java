package com.arakviel.librarysystem.domain.specification;

import com.arakviel.librarysystem.domain.impl.Audiobook;
import java.util.UUID;

/**
 * Фабрика специфікацій для аудіокниг.
 * Надає статичні методи для створення типових умов пошуку.
 */
public final class AudiobookSpecifications {

    private AudiobookSpecifications() {
        // Приватний конструктор — це утилітний клас
    }

    /**
     * Аудіокниги конкретного автора.
     */
    public static Specification<Audiobook> byAuthorId(UUID authorId) {
        return audiobook -> audiobook.getAuthorId() != null 
                && audiobook.getAuthorId().equals(authorId);
    }

    /**
     * Точний пошук за ISBN.
     */
    public static Specification<Audiobook> byIsbn(String isbn) {
        return audiobook -> audiobook.getIsbn() != null 
                && audiobook.getIsbn().equals(isbn);
    }

    /**
     * Назва містить текст (без урахування регістру).
     */
    public static Specification<Audiobook> titleContains(String text) {
        return audiobook -> audiobook.getTitle() != null 
                && audiobook.getTitle().toLowerCase().contains(text.toLowerCase());
    }

    /**
     * Тривалість в діапазоні (в секундах).
     */
    public static Specification<Audiobook> durationBetween(int minDuration, int maxDuration) {
        return audiobook -> audiobook.getDuration() >= minDuration 
                && audiobook.getDuration() <= maxDuration;
    }

    /**
     * Тривалість більше заданої (в секундах).
     */
    public static Specification<Audiobook> durationGreaterThan(int duration) {
        return audiobook -> audiobook.getDuration() > duration;
    }

    /**
     * Випущені в конкретному році.
     */
    public static Specification<Audiobook> releasedIn(int year) {
        return audiobook -> audiobook.getReleaseYear() == year;
    }

    /**
     * Випущені в діапазоні років.
     */
    public static Specification<Audiobook> releasedBetween(int startYear, int endYear) {
        return audiobook -> audiobook.getReleaseYear() >= startYear 
                && audiobook.getReleaseYear() <= endYear;
    }

    /**
     * Випущені після року (включно).
     */
    public static Specification<Audiobook> releasedAfter(int year) {
        return audiobook -> audiobook.getReleaseYear() >= year;
    }

    /**
     * Випущені до року (включно).
     */
    public static Specification<Audiobook> releasedBefore(int year) {
        return audiobook -> audiobook.getReleaseYear() <= year;
    }

    /**
     * Мають опис.
     */
    public static Specification<Audiobook> hasDescription() {
        return audiobook -> audiobook.getDescription() != null 
                && !audiobook.getDescription().trim().isEmpty();
    }

    /**
     * Мають обкладинку.
     */
    public static Specification<Audiobook> hasCover() {
        return audiobook -> audiobook.getCoverPath() != null 
                && !audiobook.getCoverPath().trim().isEmpty();
    }

    /**
     * Опис містить текст (без урахування регістру).
     */
    public static Specification<Audiobook> descriptionContains(String text) {
        return audiobook -> audiobook.getDescription() != null 
                && audiobook.getDescription().toLowerCase().contains(text.toLowerCase());
    }

    /**
     * Всі аудіокниги (порожня специфікація).
     */
    public static Specification<Audiobook> all() {
        return audiobook -> true;
    }

    /**
     * Жодної аудіокниги (завжди false).
     */
    public static Specification<Audiobook> none() {
        return audiobook -> false;
    }
}
