package com.arakviel.librarysystem.domain.specification;

import com.arakviel.librarysystem.domain.impl.Shelf;
import java.util.UUID;

/**
 * Фабрика специфікацій для полиць.
 * Надає статичні методи для створення типових умов пошуку.
 */
public final class ShelfSpecifications {

    private ShelfSpecifications() {
        // Приватний конструктор — це утилітний клас
    }

    /**
     * Полиці конкретного користувача.
     */
    public static Specification<Shelf> byUserId(UUID userId) {
        return shelf -> shelf.getUserId() != null 
                && shelf.getUserId().equals(userId);
    }

    /**
     * Назва містить текст (без урахування регістру).
     */
    public static Specification<Shelf> nameContains(String text) {
        return shelf -> shelf.getName() != null 
                && shelf.getName().toLowerCase().contains(text.toLowerCase());
    }

    /**
     * Точна назва.
     */
    public static Specification<Shelf> byName(String name) {
        return shelf -> shelf.getName() != null 
                && shelf.getName().equals(name);
    }

    /**
     * Всі полиці (порожня специфікація).
     */
    public static Specification<Shelf> all() {
        return shelf -> true;
    }

    /**
     * Жодної полиці (завжди false).
     */
    public static Specification<Shelf> none() {
        return shelf -> false;
    }
}
