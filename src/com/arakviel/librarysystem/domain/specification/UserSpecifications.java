package com.arakviel.librarysystem.domain.specification;

import com.arakviel.librarysystem.domain.enums.UserRole;
import com.arakviel.librarysystem.domain.impl.User;

/**
 * Фабрика специфікацій для користувачів.
 * Надає статичні методи для створення типових умов пошуку.
 */
public final class UserSpecifications {

    private UserSpecifications() {
        // Приватний конструктор — це утилітний клас
    }

    /**
     * Точний пошук за email.
     */
    public static Specification<User> byEmail(String email) {
        return user -> user.getEmail() != null 
                && user.getEmail().equalsIgnoreCase(email);
    }

    /**
     * Email містить текст (без урахування регістру).
     */
    public static Specification<User> emailContains(String text) {
        return user -> user.getEmail() != null 
                && user.getEmail().toLowerCase().contains(text.toLowerCase());
    }

    /**
     * За роллю.
     */
    public static Specification<User> byRole(UserRole role) {
        return user -> user.getRole() == role;
    }

    /**
     * Ім'я містить текст (без урахування регістру).
     */
    public static Specification<User> firstNameContains(String text) {
        return user -> user.getFirstName() != null 
                && user.getFirstName().toLowerCase().contains(text.toLowerCase());
    }

    /**
     * Прізвище містить текст (без урахування регістру).
     */
    public static Specification<User> lastNameContains(String text) {
        return user -> user.getLastName() != null 
                && user.getLastName().toLowerCase().contains(text.toLowerCase());
    }

    /**
     * Повне ім'я містить текст (без урахування регістру).
     */
    public static Specification<User> fullNameContains(String text) {
        return user -> {
            if (user.getFirstName() == null || user.getLastName() == null) {
                return false;
            }
            String fullName = user.getFirstName() + " " + user.getLastName();
            return fullName.toLowerCase().contains(text.toLowerCase());
        };
    }

    /**
     * Має аватар.
     */
    public static Specification<User> hasAvatar() {
        return user -> user.getAvatarPath() != null 
                && !user.getAvatarPath().trim().isEmpty();
    }

    /**
     * Є адміністратором.
     */
    public static Specification<User> isAdmin() {
        return user -> user.getRole() == UserRole.ADMIN;
    }

    /**
     * Є звичайним користувачем.
     */
    public static Specification<User> isUser() {
        return user -> user.getRole() == UserRole.USER;
    }

    /**
     * Всі користувачі (порожня специфікація).
     */
    public static Specification<User> all() {
        return user -> true;
    }

    /**
     * Жодного користувача (завжди false).
     */
    public static Specification<User> none() {
        return user -> false;
    }
}
