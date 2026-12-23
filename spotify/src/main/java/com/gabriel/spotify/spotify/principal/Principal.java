package com.gabriel.spotify.spotify.principal;

import com.gabriel.spotify.spotify.SpotifyApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.stereotype.Component;
import java.util.Scanner;

@Component
public class Principal implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception {
    Scanner leitura = new Scanner(System.in);


        System.out.println("Digite o que deseja fazer:");
        int opcao;

        System.out.println(""" 
                ============================================
                                Menu Spotify
                ============================================
                    1 - Cadastrar artista
                    2 - Cadastrar musica
                    3 - Pesquisar musica por artista
                    4 - Sair
                ============================================
                """);
        opcao = leitura.nextInt();
        switch (opcao) {
            case 1:
                System.out.println("cadastrou artista");
                break;
            case 2:
                System.out.println("cadastrou musica");
                break;
            case 3:
                System.out.println("pesquisou musica por artista");
                break;
            case 4:
                break;
        }



    }
}

