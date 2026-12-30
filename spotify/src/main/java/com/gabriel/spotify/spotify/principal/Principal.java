package com.gabriel.spotify.spotify.principal;

import com.gabriel.spotify.spotify.SpotifyApplication;
import com.gabriel.spotify.spotify.model.Artista;
import com.gabriel.spotify.spotify.model.Musica;
import com.gabriel.spotify.spotify.model.TipoArtista;
import com.gabriel.spotify.spotify.repository.ArtistaRepository;
import com.gabriel.spotify.spotify.service.ConsultaChatGPT;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

@Component
public class Principal {
    private final ArtistaRepository repositorio;
    private Scanner leitura = new Scanner(System.in);

    public Principal(ArtistaRepository repositorio) {
        this.repositorio = repositorio;
    }

    public void exibeMenu() {

        var opcao = -1;

        while (opcao!= 9){
            var menu = """ 
                    ============================================
                                    Menu Spotify
                    ============================================
                        1 - Cadastrar artistas
                        2 - Cadastrar músicas
                        3 - Listar músicas
                        4 - Buscar música por artistas
                        5 - Pesquisar dados sobre um artista
                        
                        9 - Sair
                    ============================================
                    """;

            System.out.println(menu);
            System.out.println("Digite o que deseja fazer:");
            opcao = leitura.nextInt();
            leitura.nextLine();
            switch (opcao) {
                case 1:
                    cadastrarArtistas();
                    System.out.println("cadastrou artista");
                    break;
                case 2:
                    cadastrarMusicas();
                    System.out.println("cadastrou musica");
                    break;
                case 3:
                    listarMusicas();
                    System.out.println("Listou musica");
                    break;
                case 4:
                    buscarMusicasPorArtista();
                    System.out.println("Buscou música por artistas");
                    break;
                case 5:
                    pesquisarDadosDoArtista();
                    System.out.println("Pesquisou dados sobre um artista");
                    break;
                case 9:
                    System.out.println("Saiu!");
                    break;
                default:
                    System.out.println("Opção inválida");
                    break;
            }
        }
    }

    private void cadastrarMusicas() {
        System.out.println("Cadastrar musicas de qual artista?");
        var nome = leitura.nextLine();
        Optional<Artista> artista = repositorio.findByArtistaContainingIgnoreCase(nome);
        if (artista.isPresent()) {
            System.out.println("Informe o titulo da musica: ");
            var nomeMusica = leitura.nextLine();

            System.out.println("A música pertence a um Album? (S/N)");
            var repostaAlbum = leitura.nextLine();

            if (repostaAlbum.equalsIgnoreCase("S")) {
                System.out.println("Digite o nome do Album: ");
                var nomeAlbum = leitura.nextLine();

                Musica musica = new Musica(nomeMusica, nomeAlbum);
                musica.setArtista(artista.get());
                artista.get().getMusicaList().add(musica);
                repositorio.save(artista.get());
            } else {
                var nomeAlbum = nomeMusica;

                Musica musica = new Musica(nomeMusica, nomeAlbum);
                musica.setArtista(artista.get());
                artista.get().getMusicaList().add(musica);
                repositorio.save(artista.get());
            }
        } else {
            System.out.println("Artista não encontrado");
        }
    }

    private void listarMusicas() {
        List<Artista> artistas = repositorio.findAll();
        artistas.forEach(a -> a.getMusicaList().forEach(System.out::println));
    }

    private void buscarMusicasPorArtista() {
        System.out.println("Buscar músicas de qual artista?");
        var nome = leitura.nextLine();
        List<Musica> musicas = repositorio.buscaMusicasPorArtista(nome);
        musicas.forEach(System.out::println);
    }

    private void pesquisarDadosDoArtista() {
        System.out.println("Você deseja buscar a biografia de qual artista?");
        var nome = leitura.nextLine();
        var resposta = ConsultaChatGPT.obterInformacao(nome);
        System.out.println(resposta.trim());
    }

    private void cadastrarArtistas() {
        var cadastrarNovo = "S";

        while (cadastrarNovo.equalsIgnoreCase("s")) {
            System.out.println("Informe o nome desse artista: ");
            var nome = leitura.nextLine();
            System.out.println("Informe o tipo desse artista: (solo, dupla, banda)");
            var tipo = leitura.nextLine();
            TipoArtista tipoArtista = TipoArtista.valueOf(tipo.toUpperCase());
            Artista artista = new Artista(nome, tipoArtista);
            repositorio.save(artista);
            System.out.println("Cadastrar novo artista?(S/N)");
            cadastrarNovo = leitura.nextLine();
        }
    }
}

