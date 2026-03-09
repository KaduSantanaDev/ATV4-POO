package com.fatec.ads;

public class Consulta {
    String hora;
    String data;
    Medico medico;
    Paciente paciente;
    String motivo;
    String historico;

    public void marcar(){}
    public void cancelar(){}
    public void consultar(){}
    public void realizar(){}
    public void atualizar(){}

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

    public Medico getMedico() {
        return medico;
    }

    public void setMedico(Medico medico) {
        try {
            if (medico == null) {
                throw new Exception("Médico inválido");
            }
            this.medico = medico;
        } catch (Exception e) {
            this.medico = new Medico();
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public void setPaciente(Paciente paciente) {
        try {
            if (paciente == null) {
                throw new Exception("Paciente inválido");
            }
            this.paciente = paciente;
        } catch (Exception e) {
            this.paciente = new Paciente();
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        try {
            if (motivo == null || motivo.isBlank()) {
                throw new Exception("Motivo inválido");
            }
            this.motivo = motivo;
        } catch (Exception e) {
            this.motivo = "Não informado";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public String getHistorico() {
        return historico;
    }

    public void setHistorico(String historico) {
        try {
            if (historico == null || historico.isBlank()) {
                throw new Exception("Histórico inválido");
            }
            this.historico = historico;
        } catch (Exception e) {
            this.historico = "Sem histórico";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public Consulta(String hora, String data, Medico medico, Paciente paciente, String motivo, String historico) {
        try {
            setHora(hora);
            setData(data);
            setMedico(medico);
            setPaciente(paciente);
            setMotivo(motivo);
            setHistorico(historico);
        } catch (Exception e) {
            this.hora = "00:00";
            this.data = "01/01/2000";
            this.medico = new Medico();
            this.paciente = new Paciente();
            this.motivo = "Não informado";
            this.historico = "Sem histórico";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public Consulta() {
        try {
            this.hora = "00:00";
            this.data = "01/01/2000";
            this.medico = new Medico();
            this.paciente = new Paciente();
            this.motivo = "Não informado";
            this.historico = "Sem histórico";
        } catch (Exception e) {
            this.hora = "00:00";
            this.data = "01/01/2000";
            this.medico = new Medico();
            this.paciente = new Paciente();
            this.motivo = "Não informado";
            this.historico = "Sem histórico";
            System.out.println("Ocorreu uma exceção – Valores padrões definidos");
        }
    }

    public void mostrar() {
        var s = "Consulta [getHora()=" + getHora() + ", getData()=" + getData() + ", getMedico()=" + getMedico()
                + ", getPaciente()=" + getPaciente() + ", getMotivo()=" + getMotivo() + ", getHistorico()="
                + getHistorico() + "]";
        System.out.println(s);
    }
}