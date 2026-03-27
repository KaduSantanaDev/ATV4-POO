package com.fatec.ads;

public class Recepcionista extends Funcionario {
    private String cpf;

    public Recepcionista() {
        super();
    }

    public Recepcionista(String nome, String cpf, String telefone, String senha) {
        super(nome, telefone, senha);
        this.cpf = cpf;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    @Override
    public void mostrar() {
        System.out.println("Recepcionista [getNome()=" + getNome() +
                ", getCpf()=" + getCpf() +
                ", getTelefone()=" + getTelefone() +
                ", getSenha()=" + getSenha() + "]");
    }

    public Agenda marcarAgenda() throws Exception {
        var p1 = new Paciente();
        p1.setCodigo(1);
        p1.setEmail("jose@norton.net.br");
        p1.setNome("Jose da Silva");

        var m1 = new Medico();
        m1.setCrm("234234234");
        m1.setEspecialidade("Geriatra");
        m1.setNome("Maria Antonieta");
        m1.setTelefone("2344-2344");
        m1.setSenha("123");

        var a1 = new Agenda();
        a1.setData("01/04/2026");
        a1.setHora("10:20");
        a1.setMedico(m1);
        a1.setPaciente(p1);

        return a1;
    }
}