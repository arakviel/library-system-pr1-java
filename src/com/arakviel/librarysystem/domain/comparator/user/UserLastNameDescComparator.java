package com.arakviel.librarysystem.domain.comparator.user;

import com.arakviel.librarysystem.domain.impl.User;
import java.util.Comparator;

public class UserLastNameDescComparator implements Comparator<User> {

    @Override
    public int compare(User o1, User o2) {
        return o2.getLastName().compareTo(o1.getLastName());
    }
}
