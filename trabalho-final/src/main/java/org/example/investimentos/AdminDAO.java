package org.example.investimentos;

import org.example.conectar.conexcaoBD;
import org.example.sistemaDAO.IgenericsDAO;
import org.example.user.admin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.List;

public class AdminDAO implements IgenericsDAO<admin, Integer> {

    @Override
    public void inserir(admin objeto) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();
        String sql = "INSERT INTO `sistema_bolsav`.`admin`\n" +
                "(`nivel_acesso`,\n" +
                "`estado`)\n" +
                "VALUES\n" +
                "(?,\n" +
                "?);";
        PreparedStatement stmt = c.prepareStatement(sql);
        stmt.setString(1, objeto.getNivel_acesso());
        stmt.setString(2, objeto.getEstado());

        stmt.execute();

        String sqlUsuario = "";
    }

    @Override
    public void atualizar(admin obj) throws SQLException, ClassNotFoundException {

    }

    @Override
    public void excluir(admin obj) throws SQLException, ClassNotFoundException {

    }

    @Override
    public admin consultar(Integer id) throws SQLException, ClassNotFoundException {
        return null;
    }

    @Override
    public List<admin> consultarTodos() throws SQLException, ClassNotFoundException {
        return List.of();
    }
}
