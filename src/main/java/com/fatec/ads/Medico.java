package com.fatec.ads;

public class Medico extends Funcionario {
    private String crm;
    private String especialidade;

    public Medico() {
        super();
    }

    public Medico(String nome, String crm, String telefone, String especialidade, String senha) {
        super(nome, telefone, senha);
        this.crm = crm;
        this.especialidade = especialidade;
    }

    public String getCrm() {
        return crm;
    }

    public void setCrm(String crm) throws Exception {
        if (crm == null || crm.length() < 7) {
            throw new Exception("Crm obrigatorio !");
        }
        this.crm = crm;
    }

    public String getEspecialidade() {
        return especialidade;
    }

    public void setEspecialidade(String especialidade) {
        this.especialidade = especialidade;
    }

    @Override
    public void mostrar() {
        System.out.println("Medico [getNome()=" + getNome() +
                ", getCrm()=" + getCrm() +
                ", getTelefone()=" + getTelefone() +
                ", getEspecialidade()=" + getEspecialidade() +
                ", getSenha()=" + getSenha() + "]");
    }

    public void realizarConsulta(Agenda agenda) throws Exception {
        var c1 = new Consulta();
        c1.setData(agenda.getData());
        c1.setHora(agenda.getHora());
        c1.setMedico(agenda.getMedico());
        c1.setPaciente(agenda.getPaciente());
        c1.setMotivo("Dor abdominal");
        c1.setHistorico("Apresenta dores na região do estômago, possível gastrite");

        var e1 = new Exame("01/04/2026", "Exame de sangue");
        c1.getExames().add(e1);
        c1.getExames().add(new Exame("01/04/2026", "Endoscopia"));
        c1.getReceitas().add(new Receita("01/04/2026", "Buscopan"));

        c1.mostrar();
    }
}