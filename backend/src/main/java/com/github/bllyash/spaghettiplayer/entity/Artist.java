package com.github.bllyash.spaghettiplayer.entity;

import java.time.Instant;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "artists")
public class Artist {
    @Id
    @GeneratedValue(strategy =
        GenerationType.IDENTITY
    )
    private long id;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(insertable = false,
        updatable = false)
    private Instant createdAt;

    protected Artist(){

    }

    public Artist(String name){
        this.name = name;
    }

    public Long getId(){ return id; }
    public String getName() { return name;}
    public Instant getCreatedAt() {return createdAt;}
}
