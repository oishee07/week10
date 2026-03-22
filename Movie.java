package com.example.week_10;

// Model class representing a Movie
public class Movie {

    private String title;
    private int year;
    private String genre;
    private String poster;

    // Constructor with error handling
    public Movie(String title, int year, String genre, String poster) {

        // If title is null or empty → default value
        this.title = (title != null && !title.isEmpty()) ? title : "Unknown Title";

        // If year is invalid → set to -1
        this.year = (year > 0) ? year : -1;

        // If genre is missing → default value
        this.genre = (genre != null && !genre.isEmpty()) ? genre : "Unknown Genre";

        // If poster is missing → placeholder
        this.poster = (poster != null && !poster.isEmpty()) ? poster : "placeholder";
    }

    // Getters
    public String getTitle() { return title; }

    public int getYear() { return year; }

    public String getGenre() { return genre; }

    public String getPoster() { return poster; }
}
