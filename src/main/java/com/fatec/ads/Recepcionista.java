package com.fatec.ads;

public class Recepcionista {
    String nome;
    String cpf;
    String telefone;
    String senha;

    public void acessar(){}

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        try {
            if (nome == null || nome.isBlank()) {
                throw new Exception("Nome inválido");
            }
            this.nome = nome;
        } catch (Exception e) {
            this.nome = "Não informado";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        try {
            if (cpf == null || cpf.isBlank()) {
                throw new Exception("CPF inválido");
            }
            this.cpf = cpf;
        } catch (Exception e) {
            this.cpf = "000.000.000-00";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        try {
            if (telefone == null || telefone.isBlank()) {
                throw new Exception("Telefone inválido");
            }
            this.telefone = telefone;
        } catch (Exception e) {
            this.telefone = "(00)0000-0000";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        try {
            if (senha == null || senha.isBlank()) {
                throw new Exception("Senha inválida");
            }
            this.senha = senha;
        } catch (Exception e) {
            this.senha = "1234";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public Recepcionista(String nome, String cpf, String telefone, String senha) {
        try {
            setNome(nome);
            setCpf(cpf);
            setTelefone(telefone);
            setSenha(senha);
        } catch (Exception e) {
            this.nome = "Não informado";
            this.cpf = "000.000.000-00";
            this.telefone = "(00)0000-0000";
            this.senha = "1234";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public Recepcionista() {
        try {
            this.nome = "Não informado";
            this.cpf = "000.000.000-00";
            this.telefone = "(00)0000-0000";
            this.senha = "1234";
        } catch (Exception e) {
            this.nome = "Não informado";
            this.cpf = "000.000.000-00";
            this.telefone = "(00)0000-0000";
            this.senha = "1234";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public void mostrar() {
        var s = "Recepcionista [getNome()=" + getNome() + ", getCpf()=" + getCpf() + ", getTelefone()=" + getTelefone()
                + ", getSenha()=" + getSenha() + "]";
        System.out.println(s);
    }
}