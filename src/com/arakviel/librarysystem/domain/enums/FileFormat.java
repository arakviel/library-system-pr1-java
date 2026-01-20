package com.arakviel.librarysystem.domain.enums;

public enum FileFormat {
    MP3("audio/mpeg"),
    WAV("audio/wav"),
    AAC("audio/aac"),
    M4B("audio/m4b"),
    FLAC("audio/flac");

    private final String mimeType;

    FileFormat(String mimeType) {
        this.mimeType = mimeType;
    }

    public String getMimeType() {
        return mimeType;
    }
}