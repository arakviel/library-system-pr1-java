package com.arakviel.librarysystem.domain.specification;

import com.arakviel.librarysystem.domain.enums.FileFormat;
import com.arakviel.librarysystem.domain.impl.AudiobookFile;
import java.util.UUID;

/**
 * Фабрика специфікацій для файлів аудіокниг.
 * Надає статичні методи для створення типових умов пошуку.
 */
public final class AudiobookFileSpecifications {

    private AudiobookFileSpecifications() {
        // Приватний конструктор — це утилітний клас
    }

    /**
     * Файли конкретної аудіокниги.
     */
    public static Specification<AudiobookFile> byAudiobookId(UUID audiobookId) {
        return file -> file.getAudiobookId() != null 
                && file.getAudiobookId().equals(audiobookId);
    }

    /**
     * За форматом файлу.
     */
    public static Specification<AudiobookFile> byFormat(FileFormat format) {
        return file -> file.getFormat() == format;
    }

    /**
     * Розмір більше заданого (в байтах).
     */
    public static Specification<AudiobookFile> sizeGreaterThan(long size) {
        return file -> file.getSize() > size;
    }

    /**
     * Розмір менше заданого (в байтах).
     */
    public static Specification<AudiobookFile> sizeLessThan(long size) {
        return file -> file.getSize() < size;
    }

    /**
     * Розмір в діапазоні (в байтах).
     */
    public static Specification<AudiobookFile> sizeBetween(long minSize, long maxSize) {
        return file -> file.getSize() >= minSize && file.getSize() <= maxSize;
    }

    /**
     * Шлях містить текст.
     */
    public static Specification<AudiobookFile> pathContains(String text) {
        return file -> file.getPath() != null 
                && file.getPath().toLowerCase().contains(text.toLowerCase());
    }

    /**
     * Точний шлях.
     */
    public static Specification<AudiobookFile> byPath(String path) {
        return file -> file.getPath() != null 
                && file.getPath().equals(path);
    }

    /**
     * Всі файли (порожня специфікація).
     */
    public static Specification<AudiobookFile> all() {
        return file -> true;
    }

    /**
     * Жодного файлу (завжди false).
     */
    public static Specification<AudiobookFile> none() {
        return file -> false;
    }
}
