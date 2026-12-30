package com.gabriel.spotify.spotify.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "artistas")
public class Artista {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    @Column(name = "nome_artista", unique = true)
    private String artista;
    private long ouvintes;
    private String biografia;
    private long albuns;

    @Enumerated(EnumType.STRING)
    private TipoArtista tipo;

    public Artista(String nome, TipoArtista tipo) {
        this.artista = nome;
        this.tipo = tipo;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public long getOuvintes() {
        return ouvintes;
    }

    public void setOuvintes(long ouvintes) {
        this.ouvintes = ouvintes;
    }

    public String getBiografia() {
        return biografia;
    }

    public void setBiografia(String biografia) {
        this.biografia = biografia;
    }

    public long getAlbuns() {
        return albuns;
    }

    public void setAlbuns(long albuns) {
        this.albuns = albuns;
    }

    public TipoArtista getTipo() {
        return tipo;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public List<Musica> getMusicaList() {
        return musicaList;
    }

    public void setMusicaList(List<Musica> musicaList) {
        this.musicaList = musicaList;
    }

    public void setTipo(TipoArtista tipo) {
        this.tipo = tipo;
    }

    @OneToMany(mappedBy = "artista", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<Musica> musicaList = new ArrayList<>();

    public Artista() {}

    @Override
    public String toString() {
        return
                "artista='" + artista + '\'' +
                ", ouvintes=" + ouvintes +
                ", biografia='" + biografia + '\'' +
                ", albuns=" + albuns +
                ", tipo=" + tipo +
                ", musicaList=" + musicaList
                ;
    }
}
