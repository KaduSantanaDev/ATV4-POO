package com.fatec.ads;

public class Paciente {
    private int codigo;
    private String nome;
    private String email;

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        try {
            if (codigo < 0) {
                throw new Exception("Código inválido");
            }
            this.codigo = codigo;
        } catch (Exception e) {
            this.codigo = 0;
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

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

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        try {
            if (email == null || email.length() < 6 || !email.contains("@")) {
                throw new Exception("Email completo Obrigatorio !");
            } else {
                this.email = email;
            }
        } catch (Exception e) {
            this.email = "padrao@padrao.com";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public Paciente() {
        try {
            this.codigo = 0;
            this.nome = "Não informado";
            this.email = "padrao@padrao.com";
        } catch (Exception e) {
            this.codigo = 0;
            this.nome = "Não informado";
            this.email = "padrao@padrao.com";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public Paciente(int pCodigo, String pNome, String pEmail) {
        try {
            setCodigo(pCodigo);
            setNome(pNome);
            setEmail(pEmail);
        } catch (Exception e) {
            this.codigo = 0;
            this.nome = "Não informado";
            this.email = "padrao@padrao.com";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public void mostrar() {
        var s = "Paciente [getCodigo()=" + getCodigo() + ", getNome()=" + getNome() + ", getEmail()=" + getEmail()
                + "]";
        System.out.println(s);
    }
}