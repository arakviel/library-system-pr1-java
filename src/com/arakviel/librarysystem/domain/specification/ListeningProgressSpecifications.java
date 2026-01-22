package com.arakviel.librarysystem.domain.specification;

import com.arakviel.librarysystem.domain.impl.ListeningProgress;
import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Фабрика специфікацій для прогресу прослуховування.
 * Надає статичні методи для створення типових умов пошуку.
 */
public final class ListeningProgressSpecifications {

    private ListeningProgressSpecifications() {
        // Приватний конструктор — це утилітний клас
    }

    /**
     * Прогрес конкретного користувача.
     */
    public static Specification<ListeningProgress> byUserId(UUID userId) {
        return progress -> progress.getUserId() != null 
                && progress.getUserId().equals(userId);
    }

    /**
     * Прогрес по конкретній аудіокнизі.
     */
    public static Specification<ListeningProgress> byAudiobookId(UUID audiobookId) {
        return progress -> progress.getAudiobookId() != null 
                && progress.getAudiobookId().equals(audiobookId);
    }

    /**
     * Комбінований пошук: користувач + аудіокнига.
     */
    public static Specification<ListeningProgress> byUserAndAudiobook(UUID userId, UUID audiobookId) {
        return byUserId(userId).and(byAudiobookId(audiobookId));
    }

    /**
     * Позиція більше заданої (в секундах).
     */
    public static Specification<ListeningProgress> positionGreaterThan(int position) {
        return progress -> progress.getPosition() > position;
    }

    /**
     * Позиція менше заданої (в секундах).
     */
    public static Specification<ListeningProgress> positionLessThan(int position) {
        return progress -> progress.getPosition() < position;
    }

    /**
     * Позиція в діапазоні (в секундах).
     */
    public static Specification<ListeningProgress> positionBetween(int minPosition, int maxPosition) {
        return progress -> progress.getPosition() >= minPosition 
                && progress.getPosition() <= maxPosition;
    }

    /**
     * Завершене прослуховування (позиція близька до загальної тривалості).
     * @param totalDuration загальна тривалість аудіокниги в секундах
     * @param threshold поріг завершення (наприклад, 0.95 для 95%)
     */
    public static Specification<ListeningProgress> isCompleted(int totalDuration, double threshold) {
        return progress -> progress.getPosition() >= (totalDuration * threshold);
    }

    /**
     * Завершене прослуховування (з порогом 95%).
     */
    public static Specification<ListeningProgress> isCompleted(int totalDuration) {
        return isCompleted(totalDuration, 0.95);
    }

    /**
     * Слухали після дати.
     */
    public static Specification<ListeningProgress> listenedAfter(LocalDateTime dateTime) {
        return progress -> progress.getLastListened() != null 
                && progress.getLastListened().isAfter(dateTime);
    }

    /**
     * Слухали до дати.
     */
    public static Specification<ListeningProgress> listenedBefore(LocalDateTime dateTime) {
        return progress -> progress.getLastListened() != null 
                && progress.getLastListened().isBefore(dateTime);
    }

    /**
     * Слухали в діапазоні дат.
     */
    public static Specification<ListeningProgress> listenedBetween(LocalDateTime start, LocalDateTime end) {
        return listenedAfter(start).and(listenedBefore(end));
    }

    /**
     * Початковий прогрес (позиція = 0).
     */
    public static Specification<ListeningProgress> isNotStarted() {
        return progress -> progress.getPosition() == 0;
    }

    /**
     * Є прогрес (позиція > 0).
     */
    public static Specification<ListeningProgress> hasProgress() {
        return progress -> progress.getPosition() > 0;
    }

    /**
     * Всі записи прогресу (порожня специфікація).
     */
    public static Specification<ListeningProgress> all() {
        return progress -> true;
    }

    /**
     * Жодного запису прогресу (завжди false).
     */
    public static Specification<ListeningProgress> none() {
        return progress -> false;
    }
}
