package entities;

import entities.enums.PlaylistOutputs;

import java.io.*;
import java.util.InputMismatchException;

public final class Playlist {
    private String path;

    public Playlist (String path) {
        this.path = path+"\\minha_playlist.txt";
    }

    // Metodo para criar playlist em txt
    public void criarPlaylist(Musica[] musicas) {
        try (BufferedWriter bw= new BufferedWriter(new FileWriter(path))) {
            for (Musica musica : musicas) {
                bw.write(musica.toString());
                bw.newLine();
            }

            System.out.println(PlaylistOutputs.CRIAR);
        }
        catch (IOException | IndexOutOfBoundsException e) {
            System.out.println(PlaylistOutputs.ERRO_CRIAR);
        }
    }

    // Metodo para ler a playlist
    public void lerPlayist() {
        String line;

        try (BufferedReader br= new BufferedReader(new FileReader(path))) {
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        }
        catch (IOException e) {
            System.out.println(PlaylistOutputs.ERRO_LER);
        }
    }
}
