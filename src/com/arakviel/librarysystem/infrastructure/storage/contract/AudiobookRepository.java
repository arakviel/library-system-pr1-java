package com.arakviel.librarysystem.infrastructure.storage.contract;

import com.arakviel.librarysystem.domain.impl.Audiobook;
import com.arakviel.librarysystem.infrastructure.storage.Repository;
import java.util.UUID;

public interface AudiobookRepository extends Repository<Audiobook> {

    /**
     * Видалити всі аудіокниги автора.
     * Корисно при видаленні автора (cascade) або для перевірки чи можна видалити автора.
     */
    void deleteByAuthorId(UUID authorId);
}