package com.example.demoApplication.ModelLayer;

import jakarta.persistence.Table;

@Table
public class User {
    private int id;

    public User(int id, String author, String title) {
        this.id = id;
        this.author = author;
        this.title = title;

    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    private String title;
    private String author;
}