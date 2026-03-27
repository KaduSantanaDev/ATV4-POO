package com.fatec.ads;

public class Receita extends Procedimento {

    public Receita() {
        super();
    }

    public Receita(String data, String descritivo) {
        super(data, descritivo);
    }

    public void preescrever() {
    }

    @Override
    public void mostrar() {
        System.out.println("Receita [getData()=" + getData() +
                ", getDescritivo()=" + getDescritivo() + "]");
    }
}