package com.fatec.ads;

public class Funcionario {
    protected String nome;
    protected String telefone;
    protected String senha;

    public void acessar() {
    }

    public Funcionario() {
    }

    public Funcionario(String nome, String telefone, String senha) {
        this.nome = nome;
        this.telefone = telefone;
        this.senha = senha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) throws Exception {
        if (nome == null || nome.length() <= 0) {
            throw new Exception("Informe o nome!");
        }
        this.nome = nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public void mostrar() {
        System.out.println("Funcionario [getNome()=" + getNome() +
                ", getTelefone()=" + getTelefone() +
                ", getSenha()=" + getSenha() + "]");
    }
}