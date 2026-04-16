package org.example.sistemaDAO;

import org.example.conectar.conexcaoBD;
import org.example.investimentos.historico_provento;
import org.example.user.investidor;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class historico_proventoDAO {
    public void registrarPagamento(int idUsuario, int id_provento, double valorTotal,int quantidade) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();
        String sql = "INSERT INTO `sistema_bolsav`.`historico_proventos`\n" +
                "(`id_usuario`,\n" +
                "`id_provento`,\n" +
                "`quantidade_detida`,\n" +
                "`valor_recebido`,\n" +
                "`data_credito`)\n" +
                "VALUES\n" +
                "(?,\n" +
                "?,\n" +
                "?,\n" +
                "?,\n" +
                "?);\n";
        PreparedStatement stmt = c.prepareStatement(sql);
        stmt.setInt(1, idUsuario);
        stmt.setInt(2, id_provento);
        stmt.setInt(3, quantidade);
        stmt.setDouble(4, valorTotal);
        stmt.setDate(5, new java.sql.Date(System.currentTimeMillis()));
        stmt.execute();

        String tipo ="extorno";
        investidorDAO investidorDAO = new investidorDAO();
        investidor invest = investidorDAO.consultar(id_provento);

        String sqlcaixa ="INSERT INTO `sistema_bolsav`.`caixa`\n" +
                "(`id_usuario`,\n" +
                "`tipo`,\n" +
                "`valor`,\n" +
                "`saldo_pos`\n" +
                ")\n" +
                "VALUES\n" +
                "(?,\n" +
                "?,\n" +
                "?,\n" +
                "?);";

        PreparedStatement stmtcaixa = c.prepareStatement(sqlcaixa);
        stmtcaixa.setInt(1,idUsuario );
        stmtcaixa.setString(2, tipo);
        stmtcaixa.setDouble(3, valorTotal);
        stmtcaixa.setDouble(4, invest.getSaldo());
        stmtcaixa.execute();
    }
    public List<historico_provento> consultarTodos() throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();

        String sql = "SELECT `historico_proventos`.`id`,\n" +
                "    `historico_proventos`.`id_usuario`,\n" +
                "    `historico_proventos`.`id_provento`,\n" +
                "    `historico_proventos`.`quantidade_detida`,\n" +
                "    `historico_proventos`.`valor_recebido`,\n" +
                "    `historico_proventos`.`data_credito`\n" +
                "FROM `sistema_bolsav`.`historico_proventos`";

        PreparedStatement stmt = c.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();
        List<historico_provento> listHistoricoProventos = new ArrayList<>();
        while (rs.next()) {
            historico_provento historico_provento = new historico_provento(
                    rs.getInt("id"),
                    rs.getInt("id_provento"),
                    rs.getInt("quantidade_detida"),
                    rs.getDouble("valor_recebido"),
                    rs.getDate("data_credito"),
                    rs.getInt("id_usuario")
            );
            listHistoricoProventos.add(historico_provento);

        }
        return listHistoricoProventos;
    }

}
