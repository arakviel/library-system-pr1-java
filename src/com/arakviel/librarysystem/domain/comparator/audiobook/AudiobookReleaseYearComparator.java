package com.arakviel.librarysystem.domain.comparator.audiobook;

import com.arakviel.librarysystem.domain.impl.Audiobook;
import java.util.Comparator;

public class AudiobookReleaseYearComparator implements Comparator<Audiobook> {

    @Override
    public int compare(Audiobook o1, Audiobook o2) {
        return Integer.compare(o1.getReleaseYear(), o2.getReleaseYear());
    }
}
