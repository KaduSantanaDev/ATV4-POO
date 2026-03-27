package com.fatec.ads;

public class Procedimento {
    protected String data;
    protected String descritivo;

    public void consultar() {
    }

    public Procedimento() {
    }

    public Procedimento(String data, String descritivo) {
        this.data = data;
        this.descritivo = descritivo;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public String getDescritivo() {
        return descritivo;
    }

    public void setDescritivo(String descritivo) throws Exception {
        if (descritivo == null || descritivo.length() <= 0) {
            throw new Exception("Informe o descritivo!");
        }
        this.descritivo = descritivo;
    }

    public void mostrar() {
        System.out.println("Procedimento [getData()=" + getData() +
                ", getDescritivo()=" + getDescritivo() + "]");
    }
}