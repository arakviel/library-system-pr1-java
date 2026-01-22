package com.arakviel.librarysystem.infrastructure.storage.impl;

import com.arakviel.librarysystem.domain.impl.User;
import com.arakviel.librarysystem.infrastructure.storage.JsonFilePath;
import com.arakviel.librarysystem.infrastructure.storage.JsonRepository;
import com.arakviel.librarysystem.infrastructure.storage.contract.UserRepository;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.util.List;

class JsonUserRepository extends JsonRepository<User> implements UserRepository {

    private static final Type LIST_TYPE = new TypeToken<List<User>>() {}.getType();

    public JsonUserRepository() {
        super(JsonFilePath.USERS.getPath(), LIST_TYPE);
    }
}
