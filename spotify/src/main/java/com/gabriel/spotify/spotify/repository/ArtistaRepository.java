package com.gabriel.spotify.spotify.repository;

import com.gabriel.spotify.spotify.model.Artista;
import com.gabriel.spotify.spotify.model.Musica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ArtistaRepository extends JpaRepository <Artista, Long>{
    Optional<Artista> findByArtistaContainingIgnoreCase(String nome);

    @Query("SELECT m FROM Artista a JOIN a.musicaList m WHERE a.artista ILIKE %:nome%")
    List<Musica> buscaMusicasPorArtista(String nome);
}
