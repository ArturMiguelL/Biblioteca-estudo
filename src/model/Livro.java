package model;

import interfaces.Emprestavel;

public class Livro extends Item implements Emprestavel{
    private int numeroDePaginas;
    private boolean disponivel = true;
    private Usuario usuarioAtual;
    

    public Livro(String nome, int codigo, String genero, int numeroDePaginas) {
    super(nome, codigo, genero);
    this.numeroDePaginas = numeroDePaginas;

    }

     @Override
    public void emprestar(Usuario usuario) {
       if (!disponivel) {
            System.out.println("Livro já está emprestado.");
            return;
        }
        this.usuarioAtual = usuario;
        this.disponivel = false;
    }

    @Override
    public void devolver() {
        this.usuarioAtual = null;
        this.disponivel = true;
    }

    @Override
    public boolean estaDisponivel() {
        return disponivel;
    }


    @Override
    public void exibirDetalhes() {
    System.out.println("Nome: " + getNome());
    System.out.println("Código: " + getCodigo());
    System.out.println("Gênero: " + getGenero());
    System.out.println("Páginas: " + numeroDePaginas);
}

   

    
}
