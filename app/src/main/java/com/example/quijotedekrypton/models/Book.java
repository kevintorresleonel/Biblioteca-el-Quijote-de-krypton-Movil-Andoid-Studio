package com.example.quijotedekrypton.models;

import java.io.Serializable;

public class Book implements Serializable {
    public String id;
    public String title;
    public String author;
    public int year;
    public String coverUrl;
    public String description;

    public Book(String id, String title, String author, int year, String coverUrl, String description) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.year = year;
        this.coverUrl = coverUrl;
        this.description = description;
    }
}