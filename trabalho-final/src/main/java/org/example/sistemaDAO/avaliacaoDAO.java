package org.example.sistemaDAO;

import org.example.conectar.conexcaoBD;
import org.example.investimentos.caixa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class avaliacaoDAO {

    public void inserir(String avaliacao,int id_ativo){
        try {
            Connection c = conexcaoBD.getConexaoBD();

            String sql = "INSERT INTO `sistema_bolsav`.`avaliacao`\n" +
                    "(`avaliacao`,\n" +
                    "`id_ativo`\n" +
                    ")\n" +
                    "VALUES\n" +
                    "(?,\n" +
                    "?);";
            PreparedStatement ps = c.prepareStatement(sql);
            ps.setString(1, avaliacao);
            ps.setInt(2, id_ativo);
            ps.executeUpdate();


        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

}
