package com.example.books.models;

public class Book {

    private int id;
    private String title;
    private String author;
    private int rating;
    private String dateFinished;

    public Book(int id, String title, String author, int rating, String dateFinished) {

        this.id = id;
        this.title = title;
        this.author = author;
        this.rating = rating;
        this.dateFinished = dateFinished;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getRating() {
        return rating;
    }

    public String getDateFinished() {
        return dateFinished;
    }
}