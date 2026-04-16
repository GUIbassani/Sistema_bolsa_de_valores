package org.example.sistemaDAO;

import org.example.conectar.conexcaoBD;
import org.example.user.investidor;
import org.example.user.usuario;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class movimentacaoDAO {
    public void addCompraCarteira(int id_usuario,int id_ativo,int quantidade, double preco) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();

        String sqlCarteira = "INSERT INTO `sistema_bolsav`.`carteira`\n" +
                "(`id_usuario`,\n" +
                "`id_ativo`,\n" +
                "`quantidade`,\n" +
                "`preco`)\n" +
                "VALUES\n" +
                "(?,\n" +
                "?,\n" +
                "?,\n" +
                "?);";
        PreparedStatement stmt = c.prepareStatement(sqlCarteira);
        stmt.setInt(1, id_usuario);
        stmt.setInt(2, id_ativo);
        stmt.setInt(3, quantidade);
        stmt.setDouble(4, preco);
        stmt.execute();

        String tipo ="compra";
        investidorDAO investidorDAO = new investidorDAO();
        investidor invest = investidorDAO.consultar(id_usuario);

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
        stmtcaixa.setInt(1,id_usuario );
        stmtcaixa.setString(2, tipo);
        stmtcaixa.setDouble(3, preco);
        stmtcaixa.setDouble(4, invest.getSaldo());
        stmtcaixa.execute();

    }


    public void compraefetuada(double valor, int id_usuario) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();
        String sql = "UPDATE sistema_bolsav.investidor\n" +
                "SET saldo = saldo - ?\n" +
                "WHERE id_usuario = ?";
        PreparedStatement stmt = c.prepareStatement(sql);
        stmt.setDouble(1, valor);
        stmt.setInt(2, id_usuario);
        stmt.execute();



    }

    public void depositar(double valor, usuario usuarioAtual) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();
        String sql ="UPDATE sistema_bolsav.investidor\n" +
                "SET saldo = saldo + ?\n" +
                "WHERE id_usuario = ?";
        PreparedStatement stmt = c.prepareStatement(sql);
        stmt.setDouble(1, valor);
        stmt.setInt(2, usuarioAtual.getId());

        stmt.execute();

        String tipo ="aporte";
        investidorDAO investidorDAO = new investidorDAO();
        investidor invest = investidorDAO.consultar(usuarioAtual.getId());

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
        stmtcaixa.setInt(1, usuarioAtual.getId());
        stmtcaixa.setString(2, tipo);
        stmtcaixa.setDouble(3, valor);
        stmtcaixa.setDouble(4, invest.getSaldo());
        stmtcaixa.execute();
    }

    public void depositarPorId(double valor, int id_usuario) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();
        String sql ="UPDATE sistema_bolsav.investidor\n" +
                "SET saldo = saldo + ?\n" +
                "WHERE id_usuario = ?";
        PreparedStatement stmt = c.prepareStatement(sql);
        stmt.setDouble(1, valor);
        stmt.setInt(2, id_usuario);

        stmt.execute();


    }

    public void registrarVenda(double valor, int id_usuario, Double valorLiquido) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();
        String sql = "update sistema_bolsav.investidor\n" +
                "set saldo = saldo + ?\n" +
                "where id_usuario = ?;";
        PreparedStatement stmt = c.prepareStatement(sql);
        stmt.setDouble(1, valor);
        stmt.setInt(2, id_usuario);
        stmt.execute();

        String tipo ="venda";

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
        stmtcaixa.setInt(1, id_usuario);
        stmtcaixa.setString(2, tipo);
        stmtcaixa.setDouble(3, valor);
        stmtcaixa.setDouble(4, valorLiquido);
        stmtcaixa.execute();




    }

    public void sacar(double valor, usuario usuarioatual) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();
        String sql ="UPDATE sistema_bolsav.investidor\n" +
                "SET saldo = saldo - ?\n" +
                "WHERE id_usuario = ?";

        PreparedStatement stmt = c.prepareStatement(sql);
        stmt.setDouble(1, valor);
        stmt.setInt(2, usuarioatual.getId());
        stmt.execute();

        String tipo ="retirada";
        investidorDAO investidorDAO = new investidorDAO();
        investidor invest = investidorDAO.consultar(usuarioatual.getId());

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
        stmtcaixa.setInt(1, usuarioatual.getId());
        stmtcaixa.setString(2, tipo);
        stmtcaixa.setDouble(3, valor);
        stmtcaixa.setDouble(4, invest.getSaldo());
        stmtcaixa.execute();

    }
}
