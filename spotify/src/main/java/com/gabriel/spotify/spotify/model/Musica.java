package com.gabriel.spotify.spotify.model;

import jakarta.persistence.*;

@Entity
@Table(name = "musica")

public class Musica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nome;
    private long reproducoes;
    private String album;
    @ManyToOne
    private Artista artista;



}
