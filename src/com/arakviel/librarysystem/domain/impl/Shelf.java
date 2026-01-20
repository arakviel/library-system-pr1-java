package com.arakviel.librarysystem.domain.impl;

import com.arakviel.librarysystem.domain.BaseEntity;
import com.arakviel.librarysystem.domain.exception.EntityValidationException;
import com.arakviel.librarysystem.domain.util.ValidationError;
import java.util.UUID;

public class Shelf extends BaseEntity implements Comparable<Shelf> {

    public static final String FIELD_NAME = "name";

    private UUID userId; // Assuming this is the owner or creator
    private String name;

    public Shelf() {
        super();
    }

    public Shelf(UUID userId, String name) {
        this();
        setUserId(userId);
        setName(name);

        if (!isValid()) {
            throw new EntityValidationException(getErrors());
        }
    }

    public UUID getUserId() {
        return userId;
    }

    public void setUserId(UUID userId) {
        if (userId == null) {
            addError("userId", ValidationError.USER_ID_REQUIRED.getMessage());
        }
        this.userId = userId;
        updateTimestamp();
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        clearError(FIELD_NAME);
        if (name == null || name.trim().isEmpty()) {
            addError(FIELD_NAME, ValidationError.SHELF_NAME_REQUIRED.getMessage());
        }
        this.name = name;
        updateTimestamp();
    }

    @Override
    public int compareTo(Shelf o) {
        return this.name.compareTo(o.name);
    }

    @Override
    public String toString() {
        return "Shelf{"
              + "name='" + name + "'"
              + '}';
    }
}