package com.arakviel.librarysystem.domain.util;

public enum ValidationError {
    FIRST_NAME_REQUIRED("Ім'я не може бути порожнім."),
    FIRST_NAME_LENGTH("Ім'я повинно містити від 2 до 50 символів."),
    LAST_NAME_REQUIRED("Прізвище не може бути порожнім."),
    LAST_NAME_LENGTH("Прізвище повинно містити від 2 до 50 символів."),
    PASSWORD_REQUIRED("Пароль не може бути порожнім."),
    EMAIL_REQUIRED("Електронна пошта не може бути порожньою."),
    EMAIL_FORMAT("Невірний формат електронної пошти."),
    ROLE_REQUIRED("Роль є обов'язковою."),

    // Genre
    GENRE_NAME_REQUIRED("Назва жанру не може бути порожньою."),
    GENRE_NAME_LENGTH("Назва жанру повинна містити від 2 до 50 символів."),

    // Shelf
    SHELF_NAME_REQUIRED("Назва полиці не може бути порожньою."),

    // Audiobook
    AUDIOBOOK_TITLE_REQUIRED("Назва аудіокниги не може бути порожньою."),
    AUDIOBOOK_ISBN_REQUIRED("ISBN є обов'язковим."),
    AUDIOBOOK_ISBN_FORMAT("Невірний формат ISBN-13 (наприклад, 978-3-16-148410-0 або 9783161484100)."),
    AUDIOBOOK_GENRES_EMPTY("Аудіокнига повинна мати хоча б один жанр."),
    AUDIOBOOK_AUTHOR_REQUIRED("Автор є обов'язковим."),
    AUDIOBOOK_DURATION_INVALID("Тривалість повинна бути більше 0."),
    AUDIOBOOK_YEAR_INVALID("Рік видання невірний."),
    AUDIOBOOK_DESCRIPTION_LENGTH("Опис занадто довгий (максимум 4096 символів)."),
    AUDIOBOOK_COVER_FORMAT("Невірний формат файлу обкладинки (допустимі: .jpg, .jpeg, .png, .webp)."),

    // AudiobookShelf
    AUDIOBOOK_SHELF_AUDIOBOOK_ID_REQUIRED("ID аудіокниги є обов'язковим."),
    AUDIOBOOK_SHELF_SHELF_ID_REQUIRED("ID полиці є обов'язковим."),

    // AudiobookGenre
    AUDIOBOOK_ID_REQUIRED("ID аудіокниги є обов'язковим."),
    GENRE_ID_REQUIRED("ID жанру є обов'язковим."),

    // Common
    USER_ID_REQUIRED("ID користувача є обов'язковим."),
    DESCRIPTION_LENGTH("Опис занадто довгий (максимум 4096 символів)."),
    
    // Author
    AUTHOR_FULL_NAME_REQUIRED("Ім'я автора не може бути порожнім."),
    AUTHOR_FULL_NAME_LENGTH("Ім'я автора повинно містити від 2 до 100 символів."),

    // AudiobookFile
    FILE_AUDIOBOOK_ID_REQUIRED("ID аудіокниги для файлу є обов'язковим."),
    FILE_PATH_REQUIRED("Шлях до файлу не може бути порожнім."),
    FILE_FORMAT_REQUIRED("Формат файлу є обов'язковим."),
    FILE_SIZE_INVALID("Розмір файлу повинен бути більше 0."),

    // ListeningProgress
    PROGRESS_USER_ID_REQUIRED("ID користувача для прогресу є обов'язковим."),
    PROGRESS_AUDIOBOOK_ID_REQUIRED("ID аудіокниги для прогресу є обов'язковим."),
    PROGRESS_TIMESTAMP_INVALID("Часова мітка прогресу не може бути від'ємною.");

    private final String message;

    ValidationError(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }
}
