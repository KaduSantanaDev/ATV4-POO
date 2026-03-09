package com.fatec.ads;

public class Receita {
    String consulta;
    String data;
    String descritivo;

    public Receita(String consulta, String data, String descritivo) {
        try {
            setConsulta(consulta);
            setData(data);
            setDescritivo(descritivo);
        } catch (Exception e) {
            this.consulta = "Não informada";
            this.data = "01/01/2000";
            this.descritivo = "Sem descrição";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public void preescrever(){}
    public void consultar(){}

    public String getConsulta() {
        return consulta;
    }

    public void setConsulta(String consulta) {
        try {
            if (consulta == null || consulta.isBlank()) {
                throw new Exception("Consulta inválida");
            }
            this.consulta = consulta;
        } catch (Exception e) {
            this.consulta = "Não informada";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        try {
            if (data == null || data.isBlank()) {
                throw new Exception("Data inválida");
            }
            this.data = data;
        } catch (Exception e) {
            this.data = "01/01/2000";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public String getDescritivo() {
        return descritivo;
    }

    public void setDescritivo(String descritivo) {
        try {
            if (descritivo == null || descritivo.isBlank()) {
                throw new Exception("Descritivo inválido");
            }
            this.descritivo = descritivo;
        } catch (Exception e) {
            this.descritivo = "Sem descrição";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public Receita() {
        try {
            this.consulta = "Não informada";
            this.data = "01/01/2000";
            this.descritivo = "Sem descrição";
        } catch (Exception e) {
            this.consulta = "Não informada";
            this.data = "01/01/2000";
            this.descritivo = "Sem descrição";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public void mostrar() {
        var s = "Receita [getConsulta()=" + getConsulta() + ", getData()=" + getData() + ", getDescritivo()="
                + getDescritivo() + "]";
        System.out.println(s);
    }
}