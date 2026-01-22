package com.arakviel.librarysystem.domain.impl;

import com.arakviel.librarysystem.domain.BaseEntity;
import com.arakviel.librarysystem.domain.exception.EntityValidationException;
import com.arakviel.librarysystem.domain.util.ValidationError;
import java.util.UUID;

public class AudiobookGenre extends BaseEntity {

    public static final String FIELD_AUDIOBOOK_ID = "audiobookId";
    public static final String FIELD_GENRE_ID = "genreId";

    private UUID audiobookId;
    private UUID genreId;

    public AudiobookGenre() {
        super();
    }

    public AudiobookGenre(UUID audiobookId, UUID genreId) {
        this();
        setAudiobookId(audiobookId);
        setGenreId(genreId);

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
            addError(FIELD_AUDIOBOOK_ID, ValidationError.AUDIOBOOK_ID_REQUIRED.getMessage());
        }
        this.audiobookId = audiobookId;
        updateTimestamp();
    }

    public UUID getGenreId() {
        return genreId;
    }

    public void setGenreId(UUID genreId) {
        clearError(FIELD_GENRE_ID);
        if (genreId == null) {
            addError(FIELD_GENRE_ID, ValidationError.GENRE_ID_REQUIRED.getMessage());
        }
        this.genreId = genreId;
        updateTimestamp();
    }

    @Override
    public String toString() {
        return "AudiobookGenre{" +
                "audiobookId=" + audiobookId +
                ", genreId=" + genreId +
                '}';
    }
}
