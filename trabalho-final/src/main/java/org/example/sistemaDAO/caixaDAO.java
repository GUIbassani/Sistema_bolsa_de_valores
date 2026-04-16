package org.example.sistemaDAO;

import org.example.conectar.conexcaoBD;
import org.example.investimentos.caixa;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class caixaDAO {

    public List<caixa> carregarTodos() throws SQLException, ClassNotFoundException {
        try{

            Connection c = conexcaoBD.getConexaoBD();

            String sql = "SELECT `caixa`.`id`,\n" +
                    "    `caixa`.`id_usuario`,\n" +
                    "    `caixa`.`data_movimento`,\n" +
                    "    `caixa`.`tipo`,\n" +
                    "    `caixa`.`valor`,\n" +
                    "    `caixa`.`saldo_pos`\n" +
                    "FROM `sistema_bolsav`.`caixa`;";

            PreparedStatement ps = c.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            List<caixa> lista = new ArrayList<>();

            while(rs.next()){
                caixa caixa = new caixa(
                        rs.getInt("id"),
                        rs.getInt("id_usuario"),
                        rs.getDate("data_movimento"),
                        rs.getString("tipo"),
                        rs.getDouble("valor"),
                        rs.getDouble("saldo_pos")
                );
                lista.add(caixa);

            }
            return lista;

        } catch (SQLException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
    public double consultarPMPMercado(int idAtivo) throws SQLException, ClassNotFoundException {
        Connection conexao = conexcaoBD.getConexaoBD();
        double pmpMercado = 0.0;

        String sql = "SELECT SUM(preco * quantidade) / SUM(quantidade) AS pmp_mercado "
                + "FROM sistema_bolsav.carteira WHERE id_ativo = ?";

        PreparedStatement stmt = conexao.prepareStatement(sql);
        stmt.setInt(1, idAtivo);

        ResultSet rs = stmt.executeQuery();

        if (rs.next()) {
            pmpMercado = rs.getDouble("pmp_mercado");
        }

        // ... (Fechamento de recursos)
        return pmpMercado;
    }


}
