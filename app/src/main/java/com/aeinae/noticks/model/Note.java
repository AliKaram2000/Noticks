package com.aeinae.noticks.model;

import androidx.annotation.NonNull;

public class Note {
    private String title;
    private String content;

    public Note(String title, String content) {
        this.title = title;
        this.content = content;
    }

    public String getTitle() { return title; }
    public String getContent() { return content; }

    @NonNull
    @Override
    public String toString() {
        return this.title + ": " + this.content;
    }
}