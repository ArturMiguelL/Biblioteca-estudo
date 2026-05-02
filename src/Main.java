import java.util.Scanner;
import model.Usuario;
import service.*;

public class Main {

    // ✅ métodos ficam aqui — dentro da CLASSE, fora do main
    public static void cadastrarUsuario(Scanner scanner, Biblioteca biblioteca) {
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("CPF (só números): ");
        int cpf = scanner.nextInt();
        scanner.nextLine();
        biblioteca.adicionarUsuario(new Usuario(nome, cpf));
    }

    public static void realizarEmprestimo(Scanner scanner, Biblioteca biblioteca) {
        System.out.print("Código do item: ");
        int codigo = scanner.nextInt();
        scanner.nextLine();
        System.out.print("CPF do usuário: ");
        int cpf = scanner.nextInt();
        scanner.nextLine();
        biblioteca.realizarEmprestimo(codigo, cpf);
    }

    public static void realizarDevolucao(Scanner scanner, Biblioteca biblioteca) {
        System.out.print("Código do item: ");
        int codigo = scanner.nextInt();
        scanner.nextLine();
        System.out.print("CPF do usuário: ");
        int cpf = scanner.nextInt();
        scanner.nextLine();
        biblioteca.realizarDevolucao(codigo, cpf);
    }

    
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca();
        CadastroLivro cadastroLivro = new CadastroLivro();
        CadastroRevista cadastroRevista = new CadastroRevista();
        Scanner scanner = new Scanner(System.in);
        int opcao;

        do {
            System.out.println("1 - Adicionar livro");
            System.out.println("2 - Adicionar revista");
            System.out.println("3 - Listar tudo");
            System.out.println("4 - Cadastrar usuário");
            System.out.println("5 - Realizar empréstimo");
            System.out.println("6 - Devolver item");
            System.out.println("0 - Sair");
            System.out.print("Opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> biblioteca.adicionarItem(cadastroLivro.coletarDados());
                case 2 -> biblioteca.adicionarItem(cadastroRevista.coletarDados());
                case 3 -> biblioteca.listarItens();
                case 4 -> cadastrarUsuario(scanner, biblioteca);
                case 5 -> realizarEmprestimo(scanner, biblioteca);
                case 6 -> realizarDevolucao(scanner, biblioteca);
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida.");
            }
        } while (opcao != 0);
    }
}