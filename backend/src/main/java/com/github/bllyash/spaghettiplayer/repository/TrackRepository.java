package com.github.bllyash.spaghettiplayer.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.github.bllyash.spaghettiplayer.entity.Track;

public interface TrackRepository extends JpaRepository<Track, Long>{
    @Override
    @EntityGraph(attributePaths = {"album", "album.artist"})
    List<Track> findAll();
}
