package com.fatec.ads;

import java.util.ArrayList;
import java.util.List;

public class Consulta extends Agenda {
    private String motivo;
    private String historico;
    private List<Exame> exames = new ArrayList<>();
    private List<Receita> receitas = new ArrayList<>();

    public Consulta() {
        super();
    }

    public Consulta(String hora, String data, Medico medico, Paciente paciente,
                    String motivo, String historico, List<Receita> receitas, List<Exame> exames) {
        super(data, hora, medico, paciente);
        this.motivo = motivo;
        this.historico = historico;
        this.receitas = receitas;
        this.exames = exames;
    }

    public void marcar() {
    }

    public void cancelar() {
    }

    @Override
    public void consultar() {
    }

    public void realizar() {
    }

    public void atualizar() {
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) throws Exception {
        if (motivo == null || motivo.length() <= 0) {
            throw new Exception("Motivo da consulta e obrigatorio !!");
        }
        this.motivo = motivo;
    }

    public String getHistorico() {
        return historico;
    }

    public void setHistorico(String historico) {
        this.historico = historico;
    }

    public List<Exame> getExames() {
        return exames;
    }

    public void setExames(List<Exame> exames) {
        this.exames = exames;
    }

    public List<Receita> getReceitas() {
        return receitas;
    }

    public void setReceitas(List<Receita> receitas) {
        this.receitas = receitas;
    }

    @Override
    public void mostrar() {
        System.out.println("Consulta [getHora()=" + getHora() +
                ", getData()=" + getData() +
                ", getMotivo()=" + getMotivo() +
                ", getHistorico()=" + getHistorico() + "]");

        getMedico().mostrar();
        getPaciente().mostrar();

        for (var obj : exames) {
            obj.mostrar();
        }

        for (var obj : receitas) {
            obj.mostrar();
        }
    }
}