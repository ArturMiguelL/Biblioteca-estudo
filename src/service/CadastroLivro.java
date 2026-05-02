package service;

import java.util.ArrayList;
import java.util.Scanner;

import model.Livro;

public class CadastroLivro {
    private Scanner Scanner = new Scanner(System.in);

    public Livro coletarDados(){
        System.out.println("Nome: ");
        String nome = Scanner.nextLine();

        System.out.println("Codigo: ");
        int codigo = Scanner.nextInt();
        Scanner.nextLine();

        System.out.print("Gênero: ");
        String genero = Scanner.nextLine();

        System.out.print("Número de páginas: ");
        int paginas = Scanner.nextInt();
        Scanner.nextLine();

        return new Livro(nome, codigo, genero, paginas);
    }

}
