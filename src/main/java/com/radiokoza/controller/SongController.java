package com.radiokoza.controller;

import com.radiokoza.model.Song;
import com.radiokoza.repository.SongRepository;
import com.radiokoza.service.SongService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/songs")
@CrossOrigin(origins = "${app.cors.allowed-origin}")
public class SongController {
    private final SongService songService;

    public SongController(SongService songService) {
        this.songService = songService;
    }

    @GetMapping
    public List<Song> getAllSongs() {
        return songService.getAllSongs();
    }

    @PostMapping
    public Song addSong(@RequestBody Song song) {
        return songService.saveSong(song);
    }

    @DeleteMapping("/{id}")
    public void deleteSong(@PathVariable Long id) {
        songService.deleteSong(id);
    }

    @PutMapping("/{id}")
    public Song updateSong(
            @PathVariable Long id,
            @RequestBody Song song) {

        song.setId(id);
        return songService.saveSong(song);
    }

}
