package com.arakviel.librarysystem.domain.impl;

import com.arakviel.librarysystem.domain.BaseEntity;
import com.arakviel.librarysystem.domain.exception.EntityValidationException;
import com.arakviel.librarysystem.domain.util.ValidationError;
import java.util.UUID;

public class AudiobookShelf extends BaseEntity {

    public static final String FIELD_AUDIOBOOK_ID = "audiobookId";
    public static final String FIELD_SHELF_ID = "shelfId";

    private UUID audiobookId;
    private UUID shelfId;

    public AudiobookShelf() {
        super();
    }

    public AudiobookShelf(UUID audiobookId, UUID shelfId) {
        this();
        setAudiobookId(audiobookId);
        setShelfId(shelfId);

        if (!isValid()) {
            throw new EntityValidationException(getErrors());
        }
    }

    public UUID getAudiobookId() {
        return audiobookId;
    }

    public void setAudiobookId(UUID audiobookId) {
        clearError(FIELD_AUDIOBOOK_ID);
        if (audiobookId == null) {
            addError(FIELD_AUDIOBOOK_ID, ValidationError.AUDIOBOOK_SHELF_AUDIOBOOK_ID_REQUIRED.getMessage());
        }
        this.audiobookId = audiobookId;
    }

    public UUID getShelfId() {
        return shelfId;
    }

    public void setShelfId(UUID shelfId) {
        clearError(FIELD_SHELF_ID);
        if (shelfId == null) {
            addError(FIELD_SHELF_ID, ValidationError.AUDIOBOOK_SHELF_SHELF_ID_REQUIRED.getMessage());
        }
        this.shelfId = shelfId;
    }

    @Override
    public String toString() {
        return "AudiobookShelf{" +
                "audiobookId=" + audiobookId +
                ", shelfId=" + shelfId +
                '}';
    }
}
