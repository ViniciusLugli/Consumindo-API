package models;

public class Titulo {
    private String nome;
    private int duracao;
    private int ano;

    public Titulo(String nome, int duracao, int ano) {
        this.nome = nome;
        this.duracao = duracao;
        this.ano = ano;
    }

    @Override
    public String toString() {
        return String.format("%s, %d, %d", nome, duracao, ano);
    }
}
