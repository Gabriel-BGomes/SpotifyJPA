package com.gabriel.spotify.spotify.repository;

import com.gabriel.spotify.spotify.model.Musica;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MusicaRepository extends JpaRepository <Musica, Long> {
}
