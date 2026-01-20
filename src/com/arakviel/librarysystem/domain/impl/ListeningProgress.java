package com.arakviel.librarysystem.domain.impl;

import com.arakviel.librarysystem.domain.BaseEntity;
import com.arakviel.librarysystem.domain.exception.EntityValidationException;
import com.arakviel.librarysystem.domain.util.ValidationError;
import java.time.LocalDateTime;
import java.util.UUID;

public class ListeningProgress extends BaseEntity {

    public static final String FIELD_USER_ID = "userId";
    public static final String FIELD_AUDIOBOOK_ID = "audiobookId";
    public static final String FIELD_POSITION = "position";
    public static final String FIELD_LAST_LISTENED = "lastListened";

    private UUID userId;
    private UUID audiobookId;
    private int position; // in seconds
    private LocalDateTime lastListened;

    public ListeningProgress() {
        super();
    }

    public ListeningProgress(UUID userId, UUID audiobookId, int position, LocalDateTime lastListened) {
        this();
        setUserId(userId);
        setAudiobookId(audiobookId);
        setPosition(position);
        setLastListened(lastListened);

        if (!isValid()) {
            throw new EntityValidationException(getErrors());
        }
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        clearError(FIELD_USER_ID);
        if (userId == null) {
            addError(FIELD_USER_ID, ValidationError.PROGRESS_USER_ID_REQUIRED.getMessage());
        }
        this.userId = userId;
        updateTimestamp();
    }

    public UUID getAudiobookId() {
        return audiobookId;
    }

    public void setAudiobookId(UUID audiobookId) {
        clearError(FIELD_AUDIOBOOK_ID);
        if (audiobookId == null) {
            addError(FIELD_AUDIOBOOK_ID, ValidationError.PROGRESS_AUDIOBOOK_ID_REQUIRED.getMessage());
        }
        this.audiobookId = audiobookId;
        updateTimestamp();
    }

    public int getPosition() {
        return position;
    }

    public void setPosition(int position) {
        clearError(FIELD_POSITION);
        if (position < 0) {
            addError(FIELD_POSITION, ValidationError.PROGRESS_TIMESTAMP_INVALID.getMessage());
        }
        this.position = position;
        updateTimestamp();
    }

    public LocalDateTime getLastListened() {
        return lastListened;
    }

    public void setLastListened(LocalDateTime lastListened) {
        // No strict validation for now, just nullable or past?
        // Assuming it's tracked automatically, but setter exists.
        this.lastListened = lastListened;
        updateTimestamp();
    }

    @Override
    public String toString() {
        return "ListeningProgress{" +
                "userId=" + userId +
                ", audiobookId=" + audiobookId +
                ", position=" + position +
                '}';
    }
}