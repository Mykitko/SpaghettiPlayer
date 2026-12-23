package com.github.bllyash.spaghettiplayer.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


import com.github.bllyash.spaghettiplayer.dto.TrackResponse;
import com.github.bllyash.spaghettiplayer.entity.Track;
import com.github.bllyash.spaghettiplayer.repository.TrackRepository;


@Service
public class TrackService {
    private final TrackRepository trackRepository;

    public TrackService(TrackRepository trackRepository){
        this.trackRepository = trackRepository;
    }

    @Transactional(readOnly = true)
    public List<TrackResponse> getAllTracks(){
        return trackRepository.findAll()
        .stream()
            .map(this::toResponse)
            .toList();
    }

    private TrackResponse toResponse(Track track){
        return new TrackResponse(track.getId(),
        track.getTitle(),
        track.getTrackNumber(),
        track.getDiscNumber(),
        track.getDurationSeconds(),
        track.getFileSize(),
        track.getAlbum().getTitle(),
        track.getAlbum().getArtist().getName()
    );
        
        
        

    }
    
}
