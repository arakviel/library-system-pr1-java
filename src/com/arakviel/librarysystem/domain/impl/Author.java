package com.arakviel.librarysystem.domain.impl;

import com.arakviel.librarysystem.domain.BaseEntity;
import com.arakviel.librarysystem.domain.exception.EntityValidationException;
import com.arakviel.librarysystem.domain.util.ValidationError;

public class Author extends BaseEntity implements Comparable<Author> {

    public static final String FIELD_FIRST_NAME = "firstName";
    public static final String FIELD_LAST_NAME = "lastName";
    public static final String FIELD_BIOGRAPHY = "biography";
    public static final String FIELD_PHOTO_PATH = "photoPath";

    private String firstName;
    private String lastName;
    private String biography;
    private String photoPath;

    public Author() {
        super();
    }

    public Author(String firstName, String lastName, String biography, String photoPath) {
        this();
        setFirstName(firstName);
        setLastName(lastName);
        setBiography(biography);
        setPhotoPath(photoPath);

        if (!isValid()) {
            throw new EntityValidationException(getErrors());
        }
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        clearError(FIELD_FIRST_NAME);
        if (firstName == null || firstName.trim().isEmpty()) {
            addError(FIELD_FIRST_NAME, ValidationError.FIRST_NAME_REQUIRED.getMessage());
        } else if (firstName.length() < 2 || firstName.length() > 50) {
            addError(FIELD_FIRST_NAME, ValidationError.FIRST_NAME_LENGTH.getMessage());
        }
        this.firstName = firstName;
        updateTimestamp();
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        clearError(FIELD_LAST_NAME);
        if (lastName == null || lastName.trim().isEmpty()) {
            addError(FIELD_LAST_NAME, ValidationError.LAST_NAME_REQUIRED.getMessage());
        } else if (lastName.length() < 2 || lastName.length() > 50) {
            addError(FIELD_LAST_NAME, ValidationError.LAST_NAME_LENGTH.getMessage());
        }
        this.lastName = lastName;
        updateTimestamp();
    }

    public String getBiography() {
        return biography;
    }

    public void setBiography(String biography) {
        clearError(FIELD_BIOGRAPHY);
        if (biography != null && biography.length() > 4096) {
            addError(FIELD_BIOGRAPHY, ValidationError.DESCRIPTION_LENGTH.getMessage());
        }
        this.biography = biography;
        updateTimestamp();
    }

    public String getPhotoPath() {
        return photoPath;
    }

    public void setPhotoPath(String photoPath) {
        this.photoPath = photoPath;
        updateTimestamp();
    }

    @Override
    public int compareTo(Author o) {
        return this.lastName.compareTo(o.lastName);
    }

    @Override
    public String toString() {
        return "Author{" +
              "firstName='" + firstName + "', " +
              "lastName='" + lastName + "'}";
    }
}