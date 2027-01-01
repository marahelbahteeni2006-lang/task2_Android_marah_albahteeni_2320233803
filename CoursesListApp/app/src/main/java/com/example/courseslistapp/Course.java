package com.example.courseslistapp;

public class Course {
    private final String title;
    private final String lessonsCount;
    private final int imageResourceId;

    public Course(String title, String lessonsCount, int imageResourceId) {
        this.title = title;
        this.lessonsCount = lessonsCount;
        this.imageResourceId = imageResourceId;
    }

    public String getTitle() {
        return title;
    }

    public String getLessonsCount() {
        return lessonsCount;
    }

    public int getImageResourceId() {
        return imageResourceId;
    }
}