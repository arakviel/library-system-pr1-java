package com.arakviel.librarysystem.domain.impl;

import com.arakviel.librarysystem.domain.BaseEntity;
import com.arakviel.librarysystem.domain.exception.EntityValidationException;
import com.arakviel.librarysystem.domain.util.ValidationError;
import java.time.Year;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public class Audiobook extends BaseEntity implements Comparable<Audiobook> {

    public static final String FIELD_AUTHOR_ID = "authorId";
    public static final String FIELD_ISBN = "isbn";
    public static final String FIELD_TITLE = "title";
    public static final String FIELD_DURATION = "duration";
    public static final String FIELD_RELEASE_YEAR = "releaseYear";

    private UUID authorId;
    private String isbn;
    private String title;
    private int duration;
    private int releaseYear;
    private String description;
    private String coverPath;

    public Audiobook() {
        super();
    }

    public Audiobook(UUID authorId, String isbn, String title, int duration, int releaseYear, String description, String coverPath) {
        this();
        setAuthorId(authorId);
        setIsbn(isbn);
        setTitle(title);
        setDuration(duration);
        setReleaseYear(releaseYear);
        setDescription(description);
        setCoverPath(coverPath);

        if (!isValid()) {
            throw new EntityValidationException(getErrors());
        }
    }

    public UUID getAuthorId() {
        return authorId;
    }

    public void setAuthorId(UUID authorId) {
        clearError(FIELD_AUTHOR_ID);
        if (authorId == null) {
            addError(FIELD_AUTHOR_ID, ValidationError.AUDIOBOOK_AUTHOR_REQUIRED.getMessage());
        }
        this.authorId = authorId;
        updateTimestamp();
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        clearError(FIELD_ISBN);
        if (isbn == null || isbn.trim().isEmpty()) {
            addError(FIELD_ISBN, ValidationError.AUDIOBOOK_ISBN_REQUIRED.getMessage());
        } else {
             // Remove hyphens and check if it is 13 digits starting with 978 or 979
             String cleanIsbn = isbn.replace("-", "").replace(" ", "");
             if (!cleanIsbn.matches("^97[89]\\d{10}$")) {
                 addError(FIELD_ISBN, ValidationError.AUDIOBOOK_ISBN_FORMAT.getMessage());
             }
        }
        this.isbn = isbn;
        updateTimestamp();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        clearError(FIELD_TITLE);
        if (title == null || title.trim().isEmpty()) {
            addError(FIELD_TITLE, ValidationError.AUDIOBOOK_TITLE_REQUIRED.getMessage());
        }
        this.title = title;
        updateTimestamp();
    }

    public int getDuration() {
        return duration;
    }

    public void setDuration(int duration) {
        clearError(FIELD_DURATION);
        if (duration <= 0) {
            addError(FIELD_DURATION, ValidationError.AUDIOBOOK_DURATION_INVALID.getMessage());
        }
        this.duration = duration;
        updateTimestamp();
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        clearError(FIELD_RELEASE_YEAR);
        if (releaseYear < 1000 || releaseYear > Year.now().getValue() + 1) { // Basic sanity check
            addError(FIELD_RELEASE_YEAR, ValidationError.AUDIOBOOK_YEAR_INVALID.getMessage());
        }
        this.releaseYear = releaseYear;
        updateTimestamp();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if (description != null && description.length() > 4096) {
             addError("description", ValidationError.AUDIOBOOK_DESCRIPTION_LENGTH.getMessage());
        }
        this.description = description;
        updateTimestamp();
    }

    public String getCoverPath() {
        return coverPath;
    }

    public void setCoverPath(String coverPath) {
        if (coverPath != null && !coverPath.isEmpty()) {
            String lower = coverPath.toLowerCase();
            if (!lower.endsWith(".jpg") && !lower.endsWith(".jpeg") && !lower.endsWith(".png") && !lower.endsWith(".webp")) {
                addError("coverPath", ValidationError.AUDIOBOOK_COVER_FORMAT.getMessage());
            }
        }
        this.coverPath = coverPath;
        updateTimestamp();
    }

    @Override
    public int compareTo(Audiobook o) {
        return this.title.compareTo(o.title);
    }

    @Override
    public String toString() {
        return "Audiobook{" +
                "title='" + title + "'" +
                ", isbn='" + isbn + "'" +
                '}';
    }
}