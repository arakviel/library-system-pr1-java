package com.arakviel.librarysystem.domain.impl;

import com.arakviel.librarysystem.domain.BaseEntity;
import com.arakviel.librarysystem.domain.exception.EntityValidationException;
import com.arakviel.librarysystem.domain.util.ValidationError;
import java.util.HashSet;
import java.util.Set;

public class Genre extends BaseEntity implements Comparable<Genre> {

    public static final String FIELD_NAME = "name";

    private String name;
    private String description;

    public Genre() {
        super();
    }

    public Genre(String name, String description) {
        this();
        setName(name);
        setDescription(description);

        if (!isValid()) {
            throw new EntityValidationException(getErrors());
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        clearError(FIELD_NAME);
        if (name == null || name.trim().isEmpty()) {
            addError(FIELD_NAME, ValidationError.GENRE_NAME_REQUIRED.getMessage());
        } else if (name.length() < 2 || name.length() > 50) {
            addError(FIELD_NAME, ValidationError.GENRE_NAME_LENGTH.getMessage());
        }
        this.name = name;
        updateTimestamp();
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        if (description != null && description.length() > 4096) {
            addError("description", ValidationError.DESCRIPTION_LENGTH.getMessage());
        }
        this.description = description;
        updateTimestamp();
    }

    @Override
    public int compareTo(Genre o) {
        return this.name.compareTo(o.name);
    }

    @Override
    public String toString() {
        return "Genre{" + 
                "name='" + name + "'" + 
                '}';
    }
}
