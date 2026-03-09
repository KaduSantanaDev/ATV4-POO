package com.fatec.ads;

public class Agenda {
    String data;
    String hora;
    String medico;
    String paciente;

    public void consultar(){}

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

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        try {
            if (hora == null || hora.isBlank()) {
                throw new Exception("Hora inválida");
            }
            this.hora = hora;
        } catch (Exception e) {
            this.hora = "00:00";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public String getMedico() {
        return medico;
    }

    public void setMedico(String medico) {
        try {
            if (medico == null || medico.isBlank()) {
                throw new Exception("Médico inválido");
            }
            this.medico = medico;
        } catch (Exception e) {
            this.medico = "Não informado";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public String getPaciente() {
        return paciente;
    }

    public void setPaciente(String paciente) {
        try {
            if (paciente == null || paciente.isBlank()) {
                throw new Exception("Paciente inválido");
            }
            this.paciente = paciente;
        } catch (Exception e) {
            this.paciente = "Não informado";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public Agenda(String data, String hora, String medico, String paciente) {
        try {
            setData(data);
            setHora(hora);
            setMedico(medico);
            setPaciente(paciente);
        } catch (Exception e) {
            this.data = "01/01/2000";
            this.hora = "00:00";
            this.medico = "Não informado";
            this.paciente = "Não informado";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public Agenda() {
        try {
            this.data = "01/01/2000";
            this.hora = "00:00";
            this.medico = "Não informado";
            this.paciente = "Não informado";
        } catch (Exception e) {
            this.data = "01/01/2000";
            this.hora = "00:00";
            this.medico = "Não informado";
            this.paciente = "Não informado";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public void mostrar() {
        var s = "Agenda [getData()=" + getData() + ", getHora()=" + getHora() + ", getMedico()=" + getMedico()
                + ", getPaciente()=" + getPaciente() + "]";
        System.out.println(s);
    }
}