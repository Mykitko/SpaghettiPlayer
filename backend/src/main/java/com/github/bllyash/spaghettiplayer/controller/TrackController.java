package com.github.bllyash.spaghettiplayer.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.bllyash.spaghettiplayer.dto.TrackResponse;
import com.github.bllyash.spaghettiplayer.service.TrackService;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("/api/tracks")
public class TrackController {
    public TrackController(TrackService trackService){
        this.trackService = trackService;
    }
    private final TrackService trackService;

    @GetMapping("")
    public List<TrackResponse> getAllTracks() {
        return trackService.getAllTracks();
    }
    
}
