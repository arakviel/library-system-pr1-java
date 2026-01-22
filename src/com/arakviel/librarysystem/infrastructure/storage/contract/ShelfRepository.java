package com.arakviel.librarysystem.infrastructure.storage.contract;

import com.arakviel.librarysystem.domain.impl.Shelf;
import com.arakviel.librarysystem.infrastructure.storage.Repository;
import java.util.UUID;

public interface ShelfRepository extends Repository<Shelf> {

    /**
     * Видалити всі полиці користувача.
     * Корисно при видаленні користувача (cascade).
     */
    void deleteByUserId(UUID userId);
}