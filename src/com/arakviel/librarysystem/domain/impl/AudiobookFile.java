package com.arakviel.librarysystem.domain.impl;

import com.arakviel.librarysystem.domain.BaseEntity;
import com.arakviel.librarysystem.domain.enums.FileFormat;
import com.arakviel.librarysystem.domain.exception.EntityValidationException;
import com.arakviel.librarysystem.domain.util.ValidationError;
import java.util.UUID;

public class AudiobookFile extends BaseEntity {

    public static final String FIELD_AUDIOBOOK_ID = "audiobookId";
    public static final String FIELD_PATH = "path";
    public static final String FIELD_FORMAT = "format";
    public static final String FIELD_SIZE = "size";

    private UUID audiobookId;
    private String path;
    private FileFormat format;
    private long size; // changed to long for bytes

    public AudiobookFile() {
        super();
    }

    public AudiobookFile(UUID audiobookId, String path, FileFormat format, long size) {
        this();
        setAudiobookId(audiobookId);
        setPath(path);
        setFormat(format);
        setSize(size);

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
            addError(FIELD_AUDIOBOOK_ID, ValidationError.FILE_AUDIOBOOK_ID_REQUIRED.getMessage());
        }
        this.audiobookId = audiobookId;
        updateTimestamp();
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        clearError(FIELD_PATH);
        if (path == null || path.trim().isEmpty()) {
            addError(FIELD_PATH, ValidationError.FILE_PATH_REQUIRED.getMessage());
        }
        this.path = path;
        updateTimestamp();
    }

    public FileFormat getFormat() {
        return format;
    }

    public void setFormat(FileFormat format) {
        clearError(FIELD_FORMAT);
        if (format == null) {
            addError(FIELD_FORMAT, ValidationError.FILE_FORMAT_REQUIRED.getMessage());
        }
        this.format = format;
        updateTimestamp();
    }

    public long getSize() {
        return size;
    }

    public void setSize(long size) {
        clearError(FIELD_SIZE);
        if (size <= 0) {
            addError(FIELD_SIZE, ValidationError.FILE_SIZE_INVALID.getMessage());
        }
        this.size = size;
        updateTimestamp();
    }

    @Override
    public String toString() {
        return "AudiobookFile{" +
                "path='" + path + "'" +
                ", format=" + format +
                ", size=" + size +
                '}';
    }
}