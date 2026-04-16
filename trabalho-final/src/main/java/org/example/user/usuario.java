package org.example.user;

import javax.swing.*;

public class usuario{
    private int id;
    private String login;
    private String email;
    private String senha;
    private String tipo_usuario;
    private String estado;

    public usuario(int id, String login, String email, String senha, String tipo_usuario, String estado) {
        this.id = id;
        this.login = login;
        this.email = email;
        this.senha = senha;
        this.tipo_usuario = tipo_usuario;
        this.estado = estado;
    }



    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getTipo_usuario() {
        return tipo_usuario;
    }

    public void setTipo_usuario(String tipo_usuario) {
        this.tipo_usuario = tipo_usuario;
    }
    public String getEstado() {
        return estado;
    }
}
