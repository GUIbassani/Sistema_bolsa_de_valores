package org.example.sistemaDAO;

import org.example.conectar.conexcaoBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class relatorioDAO {


    public double fazerPM(int id_usuario) throws SQLException, ClassNotFoundException {
        Connection conexao = conexcaoBD.getConexaoBD();

        String sql ="SELECT\n" +
                "    a.ticker,\n" +
                "    SUM(c.quantidade) AS quantidade_atual,\n" +
                "    \n" +
                "    SUM(c.preco * c.quantidade) / SUM(c.quantidade) AS preco_medio_ponderado,\n" +
                "    SUM(c.preco * c.quantidade) AS total_investido\n" +
                "FROM \n" +
                "    sistema_bolsav.carteira c\n" +
                "JOIN \n" +
                "    sistema_bolsav.ativo a ON c.id_ativo = a.id\n" +
                "WHERE \n" +
                "    c.id_usuario = ?\n" +
                "GROUP BY\n" +
                "a.ticker;";
        PreparedStatement stmt = conexao.prepareStatement(sql);
        stmt.setInt(1, id_usuario);

        ResultSet rs = stmt.executeQuery();
        if (rs.next()) {
            double PM = rs.getDouble("quantidade_atual");
            return PM;
        }
        return 0.0;
    }
}
