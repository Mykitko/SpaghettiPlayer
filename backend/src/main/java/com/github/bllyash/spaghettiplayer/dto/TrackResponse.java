package com.github.bllyash.spaghettiplayer.dto;


public record TrackResponse(Long id,
    String title,
    Integer trackNumber,
    Integer discNumber,
    Integer durationSeconds,
    Long fileSize,
    String albumTitle,
    String artistName) {
    
        
}
