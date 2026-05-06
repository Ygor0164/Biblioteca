package entities;

public class Usuario {
    private String nome;
    private int idade;
    private String email;
    private String senha;

    public Usuario(String nome, int idade, String email, String senha) {
        this.setNome(nome);
        this.setIdade(idade);
        this.email = email;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getEmail() {
        return email;
    }

    public String getSenha() {
        return senha;
    }

}
