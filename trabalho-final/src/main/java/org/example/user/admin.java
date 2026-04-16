package org.example.user;

public class admin extends usuario{

    private int id_usuario;
    private String nivel_acesso;

    public admin(int id, String login, String email, String senha, String tipo_usuario,String estado, int id_usuario, String nivel_acesso) {
        super(id, login, email, senha, tipo_usuario,estado);
        this.id_usuario = id_usuario;
        this.nivel_acesso = nivel_acesso;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public String getNivel_acesso() {
        return nivel_acesso;
    }

    public void setNivel_acesso(String nivel_acesso) {
        this.nivel_acesso = nivel_acesso;
    }
}
