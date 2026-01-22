package com.arakviel.librarysystem.infrastructure.storage;

/**
 * Enum що містить шляхи до JSON файлів для збереження даних.
 * Використовується в repository implementations.
 */
public enum JsonFilePath {
    AUDIOBOOKS("data/audiobooks.json"),
    AUTHORS("data/authors.json"),
    USERS("data/users.json"),
    GENRES("data/genres.json"),
    SHELVES("data/shelves.json"),
    AUDIOBOOK_FILES("data/audiobook_files.json"),
    LISTENING_PROGRESS("data/listening_progress.json"),
    AUDIOBOOK_SHELVES("data/audiobook_shelves.json"),
    AUDIOBOOK_GENRES("data/audiobook_genres.json");

    private final String path;

    JsonFilePath(String path) {
        this.path = path;
    }

    public String getPath() {
        return path;
    }
}
