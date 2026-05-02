package model;
public class Revista extends Item{
    private int edicao;

    public Revista(String nome, int codigo, String genero, int edicao) {
        super(nome, codigo, genero);
        this.edicao = edicao;
        
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("Nome: "+getNome());
        System.out.println("Codigo: "+getCodigo());
        System.out.println("Gênero: "+getGenero());
        System.out.println("Edição: "+edicao);
    }
    
}