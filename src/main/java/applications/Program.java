package applications;

import entities.Musica;
import entities.Playlist;
import entities.enums.SystemOutputs;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Program {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Vamos criar sua playlist!");
        System.out.println("Digite o caminho que  deseja criar o arquivo:");
        String path = sc.nextLine();

        Playlist playlist = new Playlist(path);

        System.out.println("Quantas musicas deseja adicionar?");
        Integer n = null;
        do {
            try {
                n = sc.nextInt();
                sc.nextLine(); // Limpar buffer
            } catch (InputMismatchException e) {
                System.out.println(SystemOutputs.INVALIDO);
                sc.nextLine(); // Limpar buffer
            }
        }while (n==null);

        Musica[] musicas = new Musica[n];

        for (int i = 0; i < musicas.length ; i++) {
            System.out.println("Digite o titulo da " + (i+1) + "º musica");
            String titulo = sc.nextLine();

            System.out.println("Digite o artista da " + (i+1) + "º musica");
            String artista = sc.nextLine();

            System.out.println("Digite o ano de lançamento da " + (i+1) + "º musica");
            Integer ano = null;

            try {
                ano = sc.nextInt();
                sc.nextLine(); // Limpar buffer
            } catch (InputMismatchException e) {
                System.out.println(SystemOutputs.INVALIDO);
                sc.nextLine(); // Limpar buffer
            }

            musicas[i]= new Musica(titulo, artista, ano);
        }

        playlist.criarPlaylist(musicas);

        System.out.println("Aperte ENTER para ler a playlist");
        sc.nextLine();

        playlist.lerPlayist();
    }
}
