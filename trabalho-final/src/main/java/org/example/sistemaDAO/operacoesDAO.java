package org.example.sistemaDAO;

import org.example.conectar.conexcaoBD;
import org.example.investimentos.ativos;
import org.example.investimentos.operacoes;
import org.example.user.investidor;

import java.sql.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class operacoesDAO implements IgenericsDAO<operacoes,Integer>{

    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        operacoesDAO dao = new operacoesDAO();
        operacoes opera = new operacoes(1,3,1,"compra",3,100,0.5,"desativado");
        operacoes consulta = dao.consultar(1);
        System.out.println(consulta.getEstado());
    }
    @Override
    public void inserir(operacoes operacoes) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();

        String sql = "INSERT INTO `sistema_bolsav`.`operacao`\n" +
                "(`id_usuario`,\n" +
                "`id_ativo`,\n" +
                "`tipo`,\n" +
                "`quantidade`,\n" +
                "`preco_unitario`,\n" +
                "`taxa`)\n" +
                "VALUES\n" +
                "(?,\n" +
                "?,\n" +
                "?,\n" +
                "?,\n" +
                "?,\n" +
                "?);";

        PreparedStatement ps = c.prepareStatement(sql);
        ps.setInt(1, operacoes.getId());
        ps.setInt(2, operacoes.getIdAtivo());
        ps.setString(3,operacoes.getTipoOperacao());
        ps.setInt(4,operacoes.getQuantidade());
        ps.setDouble(5,operacoes.getPrecoUnitario());
        ps.setDouble(6,operacoes.getTaxa());

        ps.execute();
    }



    @Override
    public void atualizar(operacoes obj) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();

        String sql = "UPDATE `sistema_bolsav`.`operacao`\n" +
                "SET\n" +
                "`id_usuario` = ?,\n" +
                "`id_ativo` =?,\n" +
                "`tipo` = ?,\n" +
                "`quantidade` =?,\n" +
                "`preco_unitario` =?,\n" +
                "`taxa` = ?\n" +
                "WHERE `id` = ?;";

        PreparedStatement ps = c.prepareStatement(sql);
        ps.setInt(1, obj.getIdAtivo());
        ps.setInt(2, obj.getIdAtivo());
        ps.setString(3, obj.getTipoOperacao());
        ps.setInt(4, obj.getQuantidade());
        ps.setDouble(5,obj.getPrecoUnitario());
        ps.setDouble(6,obj.getTaxa());
        ps.setInt(7, obj.getId());

        ps.executeUpdate();

    }

    @Override
    public void excluir(operacoes obj) throws SQLException, ClassNotFoundException {

        Connection c = conexcaoBD.getConexaoBD();
        String sql = "UPDATE `sistema_bolsav`.`operacao`\n" +
                "SET\n" +
                "`estado` = ?\n" +
                "WHERE `id` = ?;";
        PreparedStatement ps = c.prepareStatement(sql);
        ps.setString(1, obj.getEstado());
        ps.setInt(2, obj.getId());

        ps.execute();

    }

    @Override
    public operacoes consultar(Integer id) throws SQLException, ClassNotFoundException {

        Connection c =conexcaoBD.getConexaoBD();

        String sql = "SELECT `operacao`.`id`,\n" +
                "    `operacao`.`id_usuario`,\n" +
                "    `operacao`.`id_ativo`,\n" +
                "    `operacao`.`tipo`,\n" +
                "    `operacao`.`data_operacao`,\n" +
                "    `operacao`.`quantidade`,\n" +
                "    `operacao`.`preco_unitario`,\n" +
                "    `operacao`.`taxa`,\n" +
                "    `operacao`.`estado`\n" +
                "FROM `sistema_bolsav`.`operacao`\n" +
                "where id = ?;";


        PreparedStatement pstmt = c.prepareStatement(sql);
        pstmt.setInt(1, id);
        ResultSet rs = pstmt.executeQuery();
        operacoes op;
        if (rs.next()) {
            op = new operacoes(
                    rs.getInt("id"),
                    rs.getInt("id_usuario"),
                    rs.getInt("id_ativo"),
                    rs.getNString("tipo"),
                    rs.getInt("quantidade"),
                    rs.getDouble("preco_unitario"),
                    rs.getDouble("taxa"),
                    rs.getString("estado")

            );

            return op;
        } else {
            return null;
        }
    }

    @Override
    public List<operacoes> consultarTodos() throws SQLException, ClassNotFoundException {
        Connection c  = conexcaoBD.getConexaoBD();
        String sql = "SELECT `operacao`.`id`,\n" +
                "    `operacao`.`id_usuario`,\n" +
                "    `operacao`.`id_ativo`,\n" +
                "    `operacao`.`tipo`,\n" +
                "    `operacao`.`data_operacao`,\n" +
                "    `operacao`.`quantidade`,\n" +
                "    `operacao`.`preco_unitario`,\n" +
                "    `operacao`.`taxa`,\n" +
                "    `operacao`.`estado`\n" +
                "FROM `sistema_bolsav`.`operacao`;";

        PreparedStatement pstmt = c.prepareStatement(sql);
        ResultSet rs = pstmt.executeQuery();
        List<operacoes> listaop = new ArrayList<>();
        while (rs.next()) {
            operacoes op = new operacoes(
                    rs.getInt("id"),
                    rs.getInt("id_usuario"),
                    rs.getInt("id_ativo"),
                    rs.getNString("tipo"),
                    rs.getInt("quantidade"),
                    rs.getDouble("preco_unitario"),
                    rs.getDouble("taxa"),
                    rs.getString("estado")
            );
            listaop.add(op);
        }
        return listaop;
    }
}
