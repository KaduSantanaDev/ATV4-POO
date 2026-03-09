package com.fatec.ads;

public class Medico {
    String nome;
    String crm;
    String telefone;
    String especialidade;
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

    public String getCrm() {
        return crm;
    }

    public void setCrm(String crm) {
        try {
            if (crm == null || crm.isBlank()) {
                throw new Exception("CRM inválido");
            }
            this.crm = crm;
        } catch (Exception e) {
            this.crm = "000000";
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

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        try {
            if (especialidade == null || especialidade.isBlank()) {
                throw new Exception("Especialidade inválida");
            }
            this.especialidade = especialidade;
        } catch (Exception e) {
            this.especialidade = "Clínico Geral";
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

    public Medico(String nome, String crm, String telefone, String especialidade, String senha) {
        try {
            setNome(nome);
            setCrm(crm);
            setTelefone(telefone);
            setEspecialidade(especialidade);
            setSenha(senha);
        } catch (Exception e) {
            this.nome = "Não informado";
            this.crm = "000000";
            this.telefone = "(00)0000-0000";
            this.especialidade = "Clínico Geral";
            this.senha = "1234";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public Medico() {
        try {
            this.nome = "Não informado";
            this.crm = "000000";
            this.telefone = "(00)0000-0000";
            this.especialidade = "Clínico Geral";
            this.senha = "1234";
        } catch (Exception e) {
            this.nome = "Não informado";
            this.crm = "000000";
            this.telefone = "(00)0000-0000";
            this.especialidade = "Clínico Geral";
            this.senha = "1234";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public void mostrar() {
        var s = "Medico [getNome()=" + getNome() + ", getCrm()=" + getCrm() + ", getTelefone()=" + getTelefone()
                + ", getEspecialidade()=" + getEspecialidade() + ", getSenha()=" + getSenha() + "]";
        System.out.println(s);
    }
}