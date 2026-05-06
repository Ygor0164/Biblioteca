package entities;

public class Livro {
    private String nome;
    private String classificacao;
    private String descricao;
    private String Autor;

    public Livro(String nome, String classificacao, String descricao, String autor) {
        this.setNome(nome);
        this.setClassificacao(classificacao);
        this.setDescricao(descricao);
        this.setAutor(autor);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(String classificacao) {
        this.classificacao = classificacao;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getAutor() {
        return Autor;
    }

    public void setAutor(String autor) {
        Autor = autor;
    }
}
