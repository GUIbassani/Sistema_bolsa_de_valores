package org.example.sistemaDAO;

import org.example.user.admin;
import org.example.conectar.conexcaoBD;

import java.sql.*;
import java.util.List;

public class adminDAO implements IgenericsDAO<admin,Integer>{

    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        adminDAO dao = new adminDAO();
        admin adm = new admin(0,"admin","adm@gmail.com","admin123","admin","ativado",0,"total");
        dao.inserir(adm);

    }
    @Override
    public void inserir(admin objeto) throws SQLException, ClassNotFoundException {
        Connection conexao = conexcaoBD.getConexaoBD();

        String Sql = "INSERT INTO `sistema_bolsav`.`usuario`\n" +
                "(`login`,\n" +
                "`senha`,\n" +
                "`tipo_usuario`,\n" +
                "`email`)\n" +
                "VALUES\n" +
                "(?,\n" +
                "md5(?),\n" +
                "?,\n" +
                "?);";
        PreparedStatement stmt = conexao.prepareStatement(Sql,  Statement.RETURN_GENERATED_KEYS);
        stmt.setString(1, objeto.getLogin());
        stmt.setString(2, objeto.getSenha());
        stmt.setString(3, objeto.getTipo_usuario());
        stmt.setString(4, objeto.getEmail());
        stmt.executeUpdate();
        ResultSet rs = stmt.getGeneratedKeys();


        if (rs.next()) {
            objeto.setId(rs.getInt(1));
        }

        String sql="INSERT INTO `sistema_bolsav`.`admin`\n" +
                "(`id_usuario`,\n" +
                "`nivel_acesso`,\n" +
                "`estado`)\n" +
                "VALUES\n" +
                "(?,\n" +
                "?,\n" +
                "?);";
        PreparedStatement pstmt = conexao.prepareStatement(sql);
        pstmt.setInt(1,objeto.getId());
        pstmt.setString(2,objeto.getNivel_acesso());
        pstmt.setString(3,objeto.getEstado());
        pstmt.executeUpdate();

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
