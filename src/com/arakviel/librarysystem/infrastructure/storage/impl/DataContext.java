package com.arakviel.librarysystem.infrastructure.storage.impl;

import com.arakviel.librarysystem.domain.Entity;
import com.arakviel.librarysystem.infrastructure.storage.Repository;
import com.arakviel.librarysystem.infrastructure.storage.contract.AudiobookFileRepository;
import com.arakviel.librarysystem.infrastructure.storage.contract.AudiobookGenreRepository;
import com.arakviel.librarysystem.infrastructure.storage.contract.AudiobookRepository;
import com.arakviel.librarysystem.infrastructure.storage.contract.AudiobookShelfRepository;
import com.arakviel.librarysystem.infrastructure.storage.contract.AuthorRepository;
import com.arakviel.librarysystem.infrastructure.storage.contract.GenreRepository;
import com.arakviel.librarysystem.infrastructure.storage.contract.ListeningProgressRepository;
import com.arakviel.librarysystem.infrastructure.storage.contract.ShelfRepository;
import com.arakviel.librarysystem.infrastructure.storage.contract.UserRepository;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/**
 * TODO: операції save, delete... вони також package private??? обдумати.
 * <p>
 * DataContext - єдина точка доступу до всіх репозиторіїв системи. Реалізує паттерн Singleton для
 * кожного репозиторія та Unit of Work для відстеження змін.
 * <p>
 * Використання:
 * <pre>{@code
 * DataContext context = new DataContext();
 * AudiobookRepository audiobooks = context.audiobooks();
 *
 * // Unit of Work
 * Author author = new Author(...);
 * context.registerNew(author);
 * context.commit(); // Зберігає всі зміни
 * }</pre>
 */
public class DataContext {

    // Singleton instance
    private static class Holder {

        private static final DataContext INSTANCE = new DataContext();
    }

    // Singleton instances для всіх репозиторіїв
    private final AudiobookRepository audiobookRepository;
    private final AuthorRepository authorRepository;
    private final UserRepository userRepository;
    private final GenreRepository genreRepository;
    private final ShelfRepository shelfRepository;
    private final AudiobookFileRepository audiobookFileRepository;
    private final ListeningProgressRepository listeningProgressRepository;
    private final AudiobookShelfRepository audiobookShelfRepository;
    private final AudiobookGenreRepository audiobookGenreRepository;

    // Unit of Work - відстеження змін
    private final Set<Entity> newEntities = new LinkedHashSet<>();
    private final Set<Entity> dirtyEntities = new LinkedHashSet<>();
    // TODO: визначити, чи оптимальна реалізація ^_^
    private final Map<Repository<? extends Entity>, Set<UUID>> deletedIdsMap = new HashMap<>();

    /**
     * Приватний конструктор для singleton pattern. Створює новий DataContext з ініціалізованими
     * репозиторіями.
     */
    private DataContext() {
        this.audiobookRepository = new JsonAudiobookRepository();
        this.authorRepository = new JsonAuthorRepository();
        this.userRepository = new JsonUserRepository();
        this.genreRepository = new JsonGenreRepository();
        this.shelfRepository = new JsonShelfRepository();
        this.audiobookFileRepository = new JsonAudiobookFileRepository();
        this.listeningProgressRepository = new JsonListeningProgressRepository();
        this.audiobookShelfRepository = new JsonAudiobookShelfRepository();
        this.audiobookGenreRepository = new JsonAudiobookGenreRepository();
    }

    /**
     * Повертає singleton instance DataContext. Thread-safe реалізація через Bill Pugh Singleton
     * pattern.
     */
    public static DataContext getInstance() {
        return Holder.INSTANCE;
    }

    // ==================== Repository Getters ====================

    /**
     * Повертає репозиторій для роботи з аудіокнигами.
     */
    public AudiobookRepository audiobooks() {
        return audiobookRepository;
    }

    /**
     * Повертає репозиторій для роботи з авторами.
     */
    public AuthorRepository authors() {
        return authorRepository;
    }

    /**
     * Повертає репозиторій для роботи з користувачами.
     */
    public UserRepository users() {
        return userRepository;
    }

    /**
     * Повертає репозиторій для роботи з жанрами.
     */
    public GenreRepository genres() {
        return genreRepository;
    }

    /**
     * Повертає репозиторій для роботи з полицями.
     */
    public ShelfRepository shelves() {
        return shelfRepository;
    }

    /**
     * Повертає репозиторій для роботи з файлами аудіокниг.
     */
    public AudiobookFileRepository audiobookFiles() {
        return audiobookFileRepository;
    }

    /**
     * Повертає репозиторій для роботи з прогресом прослуховування.
     */
    public ListeningProgressRepository listeningProgress() {
        return listeningProgressRepository;
    }

    /**
     * Повертає репозиторій для роботи зі зв'язками аудіокниг та полиць.
     */
    public AudiobookShelfRepository audiobookShelves() {
        return audiobookShelfRepository;
    }

    /**
     * Повертає репозиторій для роботи зі зв'язками аудіокниг та жанрів.
     */
    public AudiobookGenreRepository audiobookGenres() {
        return audiobookGenreRepository;
    }

    // ==================== Unit of Work ====================

    /**
     * Реєструє нову сутність для вставки.
     */
    public <T extends Entity> void registerNew(T entity) {
        removeFromDeleted(entity);
        dirtyEntities.remove(entity);
        newEntities.add(entity);
    }

    /**
     * Реєструє змінену сутність для оновлення.
     */
    public <T extends Entity> void registerDirty(T entity) {
        if (!newEntities.contains(entity) && !isDeleted(entity)) {
            dirtyEntities.add(entity);
        }
    }

    /**
     * Реєструє сутність для видалення.
     */
    public <T extends Entity> void registerDeleted(T entity) {
        if (newEntities.remove(entity)) {
            return; // Нова сутність — просто видаляємо з черги
        }
        dirtyEntities.remove(entity);
        addToDeleted(entity);
    }

    /**
     * Реєструє сутність для видалення за ID та репозиторієм.
     */
    public <T extends Entity> void registerDeletedById(Repository<T> repository, UUID id) {
        deletedIdsMap.computeIfAbsent(repository, k -> new LinkedHashSet<>()).add(id);
    }

    /**
     * Фіксує всі зміни в репозиторіях.
     */
    @SuppressWarnings("unchecked")
    public void commit() {
        // Спочатку вставляємо нові
        for (Entity entity : newEntities) {
            Repository<Entity> repo = getRepositoryForEntity(entity);
            if (repo != null) {
                repo.save(entity);
            }
        }

        // Потім оновлюємо змінені
        for (Entity entity : dirtyEntities) {
            Repository<Entity> repo = getRepositoryForEntity(entity);
            if (repo != null) {
                repo.save(entity);
            }
        }

        // Нарешті видаляємо
        for (Map.Entry<Repository<? extends Entity>, Set<UUID>> entry : deletedIdsMap.entrySet()) {
            Repository<Entity> repo = (Repository<Entity>) entry.getKey();
            for (UUID id : entry.getValue()) {
                repo.deleteById(id);
            }
        }

        // Очищаємо черги
        clear();
    }

    /**
     * Відкочує всі незбережені зміни.
     */
    public void rollback() {
        clear();
    }

    /**
     * Очищає всі черги.
     */
    public void clear() {
        newEntities.clear();
        dirtyEntities.clear();
        deletedIdsMap.clear();
    }

    /**
     * Перевіряє, чи є незбережені зміни.
     */
    public boolean hasChanges() {
        return !newEntities.isEmpty()
              || !dirtyEntities.isEmpty()
              || !deletedIdsMap.isEmpty();
    }

    /**
     * Повертає статистику змін.
     */
    public String getChangesSummary() {
        int deletedCount = deletedIdsMap.values().stream()
              .mapToInt(Set::size)
              .sum();

        return String.format(
              "New: %d, Dirty: %d, Deleted: %d",
              newEntities.size(),
              dirtyEntities.size(),
              deletedCount
        );
    }

    // ==================== Helper Methods ====================

    @SuppressWarnings("unchecked")
    private <T extends Entity> Repository<T> getRepositoryForEntity(T entity) {
        String className = entity.getClass().getSimpleName();

        return switch (className) {
            case "Audiobook" -> (Repository<T>) audiobookRepository;
            case "Author" -> (Repository<T>) authorRepository;
            case "User" -> (Repository<T>) userRepository;
            case "Genre" -> (Repository<T>) genreRepository;
            case "Shelf" -> (Repository<T>) shelfRepository;
            case "AudiobookFile" -> (Repository<T>) audiobookFileRepository;
            case "ListeningProgress" -> (Repository<T>) listeningProgressRepository;
            case "AudiobookShelf" -> (Repository<T>) audiobookShelfRepository;
            case "AudiobookGenre" -> (Repository<T>) audiobookGenreRepository;
            default -> null;
        };
    }

    private void addToDeleted(Entity entity) {
        Repository<? extends Entity> repo = getRepositoryForEntity(entity);
        if (repo != null) {
            deletedIdsMap.computeIfAbsent(repo, k -> new LinkedHashSet<>())
                  .add(entity.getId());
        }
    }

    private void removeFromDeleted(Entity entity) {
        Repository<? extends Entity> repo = getRepositoryForEntity(entity);
        if (repo != null) {
            Set<UUID> ids = deletedIdsMap.get(repo);
            if (ids != null) {
                ids.remove(entity.getId());
            }
        }
    }

    private boolean isDeleted(Entity entity) {
        Repository<? extends Entity> repo = getRepositoryForEntity(entity);
        if (repo != null) {
            Set<UUID> ids = deletedIdsMap.get(repo);
            return ids != null && ids.contains(entity.getId());
        }
        return false;
    }
}
