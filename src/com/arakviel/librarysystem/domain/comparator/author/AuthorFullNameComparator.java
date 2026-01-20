package com.arakviel.librarysystem.domain.comparator.author;

import com.arakviel.librarysystem.domain.impl.Author;
import java.util.Comparator;

public class AuthorFullNameComparator implements Comparator<Author> {

    @Override
    public int compare(Author o1, Author o2) {
        int res = o1.getLastName().compareTo(o2.getLastName());
        if (res != 0) {
            return res;
        }
        return o1.getFirstName().compareTo(o2.getFirstName());
    }
}
