package com.example.guardador_de_senhas.Model;

public class Senha {
    private int idSenha;
    private String nomeSenha;
    private String senha;

    public Senha(int idSenha, String nomeSenha, String senha) {
        this.idSenha = idSenha;
        this.nomeSenha = nomeSenha;
        this.senha = senha;
    }

    public Senha(String nomeSenha, String senha) {
        this.nomeSenha = nomeSenha;
        this.senha = senha;
    }

    public int getIdSenha() {
        return idSenha;
    }

    public void setIdSenha(int idSenha) {
        this.idSenha = idSenha;
    }

    public String getNomeSenha() {
        return nomeSenha;
    }

    public void setNomeSenha(String nomeSenha) {
        this.nomeSenha = nomeSenha;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }
}
