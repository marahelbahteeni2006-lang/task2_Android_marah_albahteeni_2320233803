package com.example.affirmationsapp;

public class Affirmation {
    private final String text;
    private final int imageResourceId;

    public Affirmation(String text, int imageResourceId) {
        this.text = text;
        this.imageResourceId = imageResourceId;
    }

    public String getText() {
        return text;
    }

    public int getImageResourceId() {
        return imageResourceId;
    }
}