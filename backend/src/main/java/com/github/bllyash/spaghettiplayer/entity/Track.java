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
@Table(name = "tracks")
public class Track {
    @Id
    @GeneratedValue(strategy =
        GenerationType.IDENTITY
    )
    private Long id;

    @Column(nullable = false)
    private String title;

    @ManyToOne(fetch = FetchType.LAZY,
        optional = false)
    @JoinColumn(name = "album_id")
    private Album album;

    private Integer trackNumber;

    @Column(nullable = false)
    private Integer discNumber;

    private Integer durationSeconds;

    @Column(nullable = false, unique = true)
    private String filePath;

    @Column(nullable = false)
    private Long fileSize;

    @Column(insertable = false,
        updatable = false)
    private Instant createdAt;

    protected Track(){
        
    }

    public Track(String title, Album album, Integer trackNumber, Integer discNumber, Integer durationSeconds,
            String filePath, Long fileSize) {
        this.title = title;
        this.album = album;
        this.trackNumber = trackNumber;
        this.discNumber = (discNumber != null) ? discNumber : 1;
        this.durationSeconds = durationSeconds;
        this.filePath = filePath;
        this.fileSize = fileSize;
    }

    public Long getId(){
        return id;
    }
    public String getTitle() {
        return title;
    }

    public Album getAlbum() {
        return album;
    }

    public Integer getTrackNumber() {
        return trackNumber;
    }

    public Integer getDiscNumber() {
        return discNumber;
    }

    public Integer getDurationSeconds() {
        return durationSeconds;
    }

    public String getFilePath() {
        return filePath;
    }

    public Long getFileSize() {
        return fileSize;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    

    
}
