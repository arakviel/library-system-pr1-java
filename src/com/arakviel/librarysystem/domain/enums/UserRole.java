package com.arakviel.librarysystem.domain.enums;

public enum UserRole {
    USER("користувач"),
    ADMIN("адміністратор");

    private final Object name;

    UserRole(String name) {
        this.name = name;
    }

    public Object getName() {
        return name;
    }
}
