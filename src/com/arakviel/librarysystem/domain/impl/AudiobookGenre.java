package com.arakviel.librarysystem.domain.impl;

import java.util.Objects;
import java.util.UUID;

public class AudiobookGenre {

    private final UUID audiobookId;
    private final UUID genreId;

    public AudiobookGenre(UUID audiobookId, UUID genreId) {
        if (audiobookId == null) {
            throw new IllegalArgumentException("Audiobook ID cannot be null");
        }
        if (genreId == null) {
            throw new IllegalArgumentException("Genre ID cannot be null");
        }
        this.audiobookId = audiobookId;
        this.genreId = genreId;
    }

    public UUID getAudiobookId() {
        return audiobookId;
    }

    public UUID getGenreId() {
        return genreId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        AudiobookGenre that = (AudiobookGenre) o;
        return Objects.equals(audiobookId, that.audiobookId) &&
                Objects.equals(genreId, that.genreId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(audiobookId, genreId);
    }

    @Override
    public String toString() {
        return "AudiobookGenre{" +
                "audiobookId=" + audiobookId +
                ", genreId=" + genreId +
                '}';
    }
}
