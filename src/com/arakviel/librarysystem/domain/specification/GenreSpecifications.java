package com.arakviel.librarysystem.domain.specification;

import com.arakviel.librarysystem.domain.impl.Genre;

/**
 * Фабрика специфікацій для жанрів.
 * Надає статичні методи для створення типових умов пошуку.
 */
public final class GenreSpecifications {

    private GenreSpecifications() {
        // Приватний конструктор — це утилітний клас
    }

    /**
     * Назва містить текст (без урахування регістру).
     */
    public static Specification<Genre> nameContains(String text) {
        return genre -> genre.getName() != null 
                && genre.getName().toLowerCase().contains(text.toLowerCase());
    }

    /**
     * Точна назва.
     */
    public static Specification<Genre> byName(String name) {
        return genre -> genre.getName() != null 
                && genre.getName().equals(name);
    }

    /**
     * Має опис.
     */
    public static Specification<Genre> hasDescription() {
        return genre -> genre.getDescription() != null 
                && !genre.getDescription().trim().isEmpty();
    }

    /**
     * Опис містить текст (без урахування регістру).
     */
    public static Specification<Genre> descriptionContains(String text) {
        return genre -> genre.getDescription() != null 
                && genre.getDescription().toLowerCase().contains(text.toLowerCase());
    }

    /**
     * Всі жанри (порожня специфікація).
     */
    public static Specification<Genre> all() {
        return genre -> true;
    }

    /**
     * Жодного жанру (завжди false).
     */
    public static Specification<Genre> none() {
        return genre -> false;
    }
}
