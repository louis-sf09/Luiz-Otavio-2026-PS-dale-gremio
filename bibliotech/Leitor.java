/*
 * Disciplina: 2026-PS
 * Projeto   : bibliotech
 * Arquivo   : Leitor.java
 * Autor     : Luiz Otávio de Souza Freo
 * Descricao : Leitor E UM TIPO DE Usuario: herda nome, matricula e entrar().
 */
public class Leitor extends Usuario {

    private int limiteEmprestimos;
    private int livrosEmMaos;   // nao estava na caixa: o codigo pediu
    private int id;             // o numero que o banco deu (Aula 48)

    public Leitor(String nome, String matricula, int limiteEmprestimos) {
        super(nome, matricula);
        this.limiteEmprestimos = limiteEmprestimos;
        this.livrosEmMaos = 0;
    }

    // Leitor que vem do banco: o construtor de cima faz o trabalho
    // inteiro, e este do acresenta o id. Ningue, esquece atributo.
    public Leitor(int id, String nome, String matricula, int limiteEmprestimos) {
        this(nome, matricula, limiteEmprestimos);
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public int getLimiteEmprestimos() {
        return limiteEmprestimos;
    }

    public int getLivrosEmMaos() {
        return livrosEmMaos;
    }

    public boolean podePegarEmprestado() {
        return livrosEmMaos < limiteEmprestimos;
    }

    public void pegouLivro() {
        this.livrosEmMaos = this.livrosEmMaos + 1;
    }

    public void devolveuLivro() {
        this.livrosEmMaos = this.livrosEmMaos - 1;
    }

    public String toString() {
        return "Leitor " + super.toString() + " - " + livrosEmMaos + " de " + limiteEmprestimos + " livros";
    }
}