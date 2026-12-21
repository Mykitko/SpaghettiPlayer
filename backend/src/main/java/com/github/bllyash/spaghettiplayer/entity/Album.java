package com.github.bllyash.spaghettiplayer.entity;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "albums")
public class Album {
    @Id
    @GeneratedValue(strategy =
        GenerationType.IDENTITY
    )
    private Long id;

    @Column(nullable = false)
    private String title;

    @ManyToOne(fetch = FetchType.LAZY,
        optional = false)
    @JoinColumn(name = "artist_id")
    private Artist artist;

    private Integer releaseYear;

    @Column(insertable = false,
        updatable = false)
    private Instant createdAt;

    protected Album() {}

    public Album(String title, Integer releaseYear, Artist artist){
        this.title = title;
        this.releaseYear = releaseYear;
        this.artist = artist;
    }

    public Long getId(){
        return id;
    }

    public String getTitle() {
        return title;
    }

    public Artist getArtist() {
        return artist;
    }

    public Integer getReleaseYear() {
        return releaseYear;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    

}
