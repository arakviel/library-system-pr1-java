package com.arakviel.librarysystem.domain.impl;

import com.arakviel.librarysystem.domain.BaseEntity;
import com.arakviel.librarysystem.domain.enums.UserRole;
import com.arakviel.librarysystem.domain.exception.EntityValidationException;
import com.arakviel.librarysystem.domain.util.ValidationError;

public class User extends BaseEntity
      implements Comparable<User> {

    public static final String FIELD_FIRST_NAME = "firstName";
    public static final String FIELD_LAST_NAME = "lastName";
    public static final String FIELD_PASSWORD = "passwordHash";
    public static final String FIELD_EMAIL = "email";
    public static final String FIELD_AVATAR_PATH = "avatarPath";
    public static final String FIELD_ROLE = "role";

    private String firstName;
    private String lastName;
    private String passwordHash;
    private String email;
    private String avatarPath;
    private UserRole role;

    public User() {
        super();
    }

    public User(String firstName, String lastName, String passwordHash, String email,
          String avatarPath, UserRole role) {
        this();
        setFirstName(firstName);
        setLastName(lastName);
        setPasswordHash(passwordHash);
        setEmail(email);
        setAvatarPath(avatarPath);
        setRole(role);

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

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        clearError(FIELD_PASSWORD);
        if (passwordHash == null || passwordHash.trim().isEmpty()) {
            addError(FIELD_PASSWORD, ValidationError.PASSWORD_REQUIRED.getMessage());
        }
        this.passwordHash = passwordHash;
        updateTimestamp();
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        clearError(FIELD_EMAIL);
        if (email == null || email.trim().isEmpty()) {
            addError(FIELD_EMAIL, ValidationError.EMAIL_REQUIRED.getMessage());
        } else if (!email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            addError(FIELD_EMAIL, ValidationError.EMAIL_FORMAT.getMessage());
        }
        this.email = email;
        updateTimestamp();
    }

    public String getAvatarPath() {
        return avatarPath;
    }

    public void setAvatarPath(String avatarPath) {
        // clearError(FIELD_AVATAR_PATH);
        this.avatarPath = avatarPath;
        updateTimestamp();
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        clearError(FIELD_ROLE);
        if (role == null) {
            addError(FIELD_ROLE, ValidationError.ROLE_REQUIRED.getMessage());
        }
        this.role = role;
        updateTimestamp();
    }

    @Override
    public int compareTo(User o) {
        return this.lastName.compareTo(o.lastName);
    }

    @Override
    public String toString() {
        return String.format("%s %s %s %s", firstName, lastName, email, role);
    }
}