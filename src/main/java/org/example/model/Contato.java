package org.example.model;

public class Contato {

    private long id;
    private String nome;
    private String email;
    private String telefone;
    private String observacao;

    public Contato(String nome, String email, String telefone, String observacao) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.observacao = observacao;
    }

    public Contato(long id, String nome, String email, String telefone, String observacao) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
        this.observacao = observacao;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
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

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getObservacao() {
        return observacao;
    }

    public void setObservacao(String observacao) {
        this.observacao = observacao;
    }
}
