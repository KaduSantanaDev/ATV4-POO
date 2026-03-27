package com.fatec.ads;

public class Exame extends Procedimento {

    public Exame() {
        super();
    }

    public Exame(String data, String descritivo) {
        super(data, descritivo);
    }

    public void solicitar() {
    }

    @Override
    public void mostrar() {
        System.out.println("Exame [getData()=" + getData() +
                ", getDescritivo()=" + getDescritivo() + "]");
    }
}