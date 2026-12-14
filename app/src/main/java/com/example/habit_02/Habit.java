package com.example.habit_02;

import java.io.Serializable;

public class Habit implements Serializable {
    private int id;
    private String username;
    private String title;
    private String description;
    private String category;
    private String frequency;
    private boolean isCompleted;

    public Habit(int id, String username, String title, String description, String category, String frequency, boolean isCompleted) {
        this.id = id;
        this.username = username;
        this.title = title;
        this.description = description;
        this.category = category;
        this.frequency = frequency;
        this.isCompleted = isCompleted;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getFrequency() { return frequency; }
    public void setFrequency(String frequency) { this.frequency = frequency; }

    public boolean isCompleted() { return isCompleted; }
    public void setCompleted(boolean completed) { isCompleted = completed; }
}
