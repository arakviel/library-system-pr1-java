package com.arakviel.librarysystem.domain.specification;

import com.arakviel.librarysystem.domain.impl.Author;

/**
 * Фабрика специфікацій для авторів.
 * Надає статичні методи для створення типових умов пошуку.
 */
public final class AuthorSpecifications {

    private AuthorSpecifications() {
        // Приватний конструктор — це утилітний клас
    }

    /**
     * Ім'я містить текст (без урахування регістру).
     */
    public static Specification<Author> firstNameContains(String text) {
        return author -> author.getFirstName() != null 
                && author.getFirstName().toLowerCase().contains(text.toLowerCase());
    }

    /**
     * Прізвище містить текст (без урахування регістру).
     */
    public static Specification<Author> lastNameContains(String text) {
        return author -> author.getLastName() != null 
                && author.getLastName().toLowerCase().contains(text.toLowerCase());
    }

    /**
     * Повне ім'я містить текст (без урахування регістру).
     */
    public static Specification<Author> fullNameContains(String text) {
        return author -> {
            if (author.getFirstName() == null || author.getLastName() == null) {
                return false;
            }
            String fullName = author.getFirstName() + " " + author.getLastName();
            return fullName.toLowerCase().contains(text.toLowerCase());
        };
    }

    /**
     * Точне співпадіння імені.
     */
    public static Specification<Author> byFirstName(String firstName) {
        return author -> author.getFirstName() != null 
                && author.getFirstName().equals(firstName);
    }

    /**
     * Точне співпадіння прізвища.
     */
    public static Specification<Author> byLastName(String lastName) {
        return author -> author.getLastName() != null 
                && author.getLastName().equals(lastName);
    }

    /**
     * Має біографію.
     */
    public static Specification<Author> hasBiography() {
        return author -> author.getBiography() != null 
                && !author.getBiography().trim().isEmpty();
    }

    /**
     * Має фото.
     */
    public static Specification<Author> hasPhoto() {
        return author -> author.getPhotoPath() != null 
                && !author.getPhotoPath().trim().isEmpty();
    }

    /**
     * Біографія містить текст (без урахування регістру).
     */
    public static Specification<Author> biographyContains(String text) {
        return author -> author.getBiography() != null 
                && author.getBiography().toLowerCase().contains(text.toLowerCase());
    }

    /**
     * Всі автори (порожня специфікація).
     */
    public static Specification<Author> all() {
        return author -> true;
    }

    /**
     * Жодного автора (завжди false).
     */
    public static Specification<Author> none() {
        return author -> false;
    }
}
