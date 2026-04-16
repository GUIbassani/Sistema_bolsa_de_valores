package org.example.sistemaDAO;

import org.example.user.usuario;

import java.sql.SQLException;

public interface logar<U> {
    public usuario logar(String login, String senha)
            throws SQLException, ClassNotFoundException;

    public void modificarSenha(int id, String senha)
            throws SQLException, ClassNotFoundException;

}
