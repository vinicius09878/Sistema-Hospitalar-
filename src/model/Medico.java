package model;

public class Medico {
    private int id; // <-- ID do médico
    private String nome;
    private String email;
    private String crm;
    private String telefone;

    // Construtores
    public Medico() {}

    public Medico(int id, String nome, String email, String crm, String telefone) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.crm = crm;
        this.telefone = telefone;
    }

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCrm() {
        return crm;
    }

    public void setCrm(String crm) {
        this.crm = crm;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}
