package com.cinebook.catalog.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
public class Movie {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;

    private String language;

    private String genre;

    private int durationMinutes;

    @Enumerated(EnumType.STRING)
    @Column(columnDefinition = "varchar(5)")
    private Certificate certificate;

    private LocalDate releaseDate;

    private String description;

    private boolean active = true;

    private LocalDateTime createdAt;

    protected Movie() { } // JPA needs an empty constructor

    public Movie(String title, String language, String genre, int
                         durationMinutes,
                 Certificate certificate, LocalDate releaseDate, String
                         description) {
        this.title = title;
        this.language = language;
        this.genre = genre;
        changeDuration(durationMinutes); // the same check as later changes
        this.certificate = certificate;
        changeReleaseDate(releaseDate);
        this.description = description;
        this.createdAt = LocalDateTime.now();
    }

    // Behaviour instead of plain setters: each method keeps the object valid.
    public void changeDuration(int minutes) {
        if (minutes < 30 || minutes > 300) {
            throw new IllegalArgumentException("Duration must be between 30 and 300 minutes");
        }
        this.durationMinutes = minutes;
    }

    public void changeReleaseDate(LocalDate newDate) {
        if (newDate == null) {
            throw new IllegalArgumentException("Release date is required");
        }
        this.releaseDate = newDate;
    }

    public void updateDetails(String title, String language, String genre,
                              Certificate certificate, String description) {
        this.title = title;
        this.language = language;
        this.genre = genre;
        this.certificate = certificate;
        this.description = description;
    }

    public void takeOffScreens() {
        this.active = false;
    }

    public boolean isNowShowing(LocalDate today) {
        return active && !releaseDate.isAfter(today);
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getLanguage() { return language; }
    public String getGenre() { return genre; }
    public int getDurationMinutes() { return durationMinutes; }
    public Certificate getCertificate() { return certificate; }
    public LocalDate getReleaseDate() { return releaseDate; }
    public String getDescription() { return description; }
    public boolean isActive() { return active; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Movie other)) return false;
        return id != null && id.equals(other.id); // same row = same movie
    }

    @Override
    public int hashCode() {
        return getClass().hashCode(); // stays the same before and after save
    }

    @Override
    public String toString() {
        return "Movie{id=" + id + ", title='" + title + "', language='" +
                language + "'}";
    }
}
