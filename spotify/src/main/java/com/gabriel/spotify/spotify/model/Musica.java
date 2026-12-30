package com.gabriel.spotify.spotify.model;

import jakarta.persistence.*;

@Entity
@Table(name = "musicas")

public class Musica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nome;
    private long reproducoes;
    private String album;

    public Musica(){}

    public Musica(String nomeMusica,String nomeAlbum) {
        this.nome = nomeMusica;
        this.album = nomeAlbum;
    }

    public String getNome() {
        return nome;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Artista getArtista() {
        return artista;
    }

    public void setArtista(Artista artista) {
        this.artista = artista;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public long getReproducoes() {
        return reproducoes;
    }

    public void setReproducoes(long reproducoes) {
        this.reproducoes = reproducoes;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    @ManyToOne
    private Artista artista;

    @Override
    public String toString() {
        return
                "nome='" + nome + '\'' +
                ", reproducoes=" + reproducoes +
                ", album='" + album + '\'' +
                ", artista=" + artista.getArtista();
    }
}
