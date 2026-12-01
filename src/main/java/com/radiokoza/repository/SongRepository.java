package com.radiokoza.repository;

import com.radiokoza.model.Song;
import jakarta.persistence.Entity;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SongRepository extends JpaRepository<Song, Long> {

    @Override
    @EntityGraph(attributePaths = "genres")
    List<Song> findAll();
}
