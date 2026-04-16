package org.example.sistemaDAO;

import org.example.conectar.conexcaoBD;
import org.example.investimentos.Provento;

import javax.xml.crypto.Data;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class proventoDAO {
    public void cadastrar(Provento p) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();

        String sql = "INSERT INTO `sistema_bolsav`.`provento`\n" +
                "(`id_ativo`,\n" +
                "`tipo`,\n" +
                "`valor_por_cota`,\n" +
                "`data_pagamento`)\n" +
                "VALUES\n" +
                "(?,\n" +
                "?,\n" +
                "?,\n" +
                "?);";

        PreparedStatement stmt = c.prepareStatement(sql);
        stmt.setInt(1, p.getId_ativo());
        stmt.setString(2, p.getTipo());
        stmt.setDouble(3, p.getValor_cota());
        stmt.setDate(4, new java.sql.Date(p.getData_pagamento().getTime()));

        stmt.execute();
    }
    public List<Provento> consultartodos() throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();
        String sql = "SELECT `provento`.`id`,\n" +
                "    `provento`.`id_ativo`,\n" +
                "    `provento`.`tipo`,\n" +
                "    `provento`.`valor_por_cota`,\n" +
                "    `provento`.`data_pagamento`,\n" +
                "    `provento`.`status_pagamento`\n" +
                "FROM `sistema_bolsav`.`provento`";

        PreparedStatement stmt = c.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();
        List<Provento> lista = new ArrayList<>();
        while (rs.next()) {
            Provento provento = new Provento(
                   rs.getInt("id"),
                   rs.getInt("id_ativo"),
                   rs.getString("tipo"),
                   rs.getDouble("valor_por_cota"),
                   rs.getDate("data_pagamento"),
                   rs.getString("status_pagamento")
            );
            lista.add(provento);
        }
        return lista;
    }

    public List<Provento> consultarPendentes() throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();

        String sql = "SELECT `provento`.`id`,\n" +
                "    `provento`.`id_ativo`,\n" +
                "    `provento`.`tipo`,\n" +
                "    `provento`.`valor_por_cota`,\n" +
                "    `provento`.`data_pagamento`,\n" +
                "    `provento`.`status_pagamento`\n" +
                "FROM `sistema_bolsav`.`provento`\n" +
                "where status_pagamento = 'nao pago' and data_pagamento <= CURRENT_DATE()";


        PreparedStatement ps = c.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        List<Provento> listaProventos = new ArrayList<>();

        while (rs.next()) {

            Provento p = new Provento(
                    rs.getInt("id"),
                    rs.getInt("id_ativo"),
                    rs.getString("tipo"),
                    rs.getDouble("valor_por_cota"),
                    rs.getDate("data_pagamento"),
                    rs.getString("status_pagamento")
            );
            listaProventos.add(p);
        }

        return listaProventos;
    }

    public void marcarComoProcessado(int idProvento) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();

        String sql = "UPDATE sistema_bolsav.provento SET status_pagamento = 'pago' WHERE id = ?";
        PreparedStatement stmt = c.prepareStatement(sql);
        stmt.setInt(1, idProvento);
        stmt.execute();
    }

}
