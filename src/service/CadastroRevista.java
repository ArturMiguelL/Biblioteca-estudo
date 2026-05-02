package service;
import java.util.Scanner;
import model.Revista;

public class CadastroRevista {
    Scanner Scanner = new Scanner(System.in);

    public Revista coletarDados(){

        System.out.println("Nome: ");
        String nome = Scanner.nextLine();

        System.out.println("Codigo: ");
        int codigo = Scanner.nextInt();
        Scanner.nextLine();

        System.out.println("Gênero: ");
        String genero = Scanner.nextLine();

        System.out.println("Número da Edição: ");
        int edicao = Scanner.nextInt();
        Scanner.nextLine(); 

        return new Revista(nome, codigo, genero, edicao);
    }

}
