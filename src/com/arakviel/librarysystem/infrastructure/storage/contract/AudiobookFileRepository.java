package com.arakviel.librarysystem.infrastructure.storage.contract;

import com.arakviel.librarysystem.domain.impl.AudiobookFile;
import com.arakviel.librarysystem.infrastructure.storage.Repository;
import java.util.UUID;

public interface AudiobookFileRepository extends Repository<AudiobookFile> {

    /**
     * Видалити всі файли аудіокниги.
     * Корисно при видаленні аудіокниги (cascade).
     */
    void deleteByAudiobookId(UUID audiobookId);
}