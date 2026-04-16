package org.example.sistemaDAO;

import org.example.investimentos.ativos;
import org.example.conectar.conexcaoBD;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ativosDAO implements IgenericsDAO<ativos,Integer>{


    @Override
    public void inserir(ativos objeto) throws SQLException, ClassNotFoundException
    {

        Connection c = conexcaoBD.getConexaoBD();


        String Sql = "INSERT INTO `sistema_bolsav`.`ativo`\n" +
                "(\n" +
                "`ticker`,\n" +
                "`tipo`,\n" +
                "`segmento`,\n" +
                "`quantidade`,\n" +
                "`estado`,\n" +
                "`preco`," +
                "`taxa`)" +
                "VALUES\n" +
                "(?,\n" +
                "?,\n" +
                "?,\n" +
                "?,\n" +
                "?,\n" +
                "?,\n" +
                "?);";
        PreparedStatement stmt = c.prepareStatement(Sql);
        stmt.setString(1, objeto.getTicker());
        stmt.setString(2, objeto.getTipo());
        stmt.setString(3, objeto.getSegmento());
        stmt.setInt(4, objeto.getQuantidade());
        stmt.setString(5, objeto.getEstado());
        stmt.setDouble(6, objeto.getPreco());
        stmt.setInt(7, objeto.getTaxa());


        stmt.execute();


    }
    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        ativos at = new ativos(1,"365","açao","po",3,"ativo",0,0);

        ativosDAO dao = new ativosDAO();

        dao.excluir(at);
    }
    @Override
    public void atualizar(ativos obj) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();
        String sql ="UPDATE `sistema_bolsav`.`ativo`\n" +
                "SET\n" +
                "`ticker` = ?,\n" +
                "`tipo` = ?,\n" +
                "`segmento` = ?,\n" +
                "`quantidade` =?,\n" +
                "`estado` = ?,\n" +
                "`preco` = ?,\n" +
                "`taxa` =?\n" +
                "WHERE `id` =?;";

        PreparedStatement stmt = c.prepareStatement(sql);
        stmt.setString(1, obj.getTicker());
        stmt.setString(2, obj.getTipo());
        stmt.setString(3, obj.getSegmento());
        stmt.setInt(4, obj.getQuantidade());
        stmt.setString(5, obj.getEstado());
        stmt.setDouble(6, obj.getPreco());
        stmt.setInt(7, obj.getTaxa());
        stmt.setInt(8, obj.getId());
        


        stmt.execute();

    }

    public void Quantidade_comprada(int quantidade,int id_ativo) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();

        String sql ="UPDATE `sistema_bolsav`.`ativo`\n" +
                "SET\n" +
                " quantidade = quantidade - ?\n" +
                "WHERE `id` = ?";
        PreparedStatement stmt = c.prepareStatement(sql);
        stmt.setInt(1, quantidade);
        stmt.setInt(2, id_ativo);

        stmt.execute();
    }


    public List<ativos> consultarPorUsuario(int idUsuario) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();
        String sql = "SELECT\n" +
                "a.id,\n" +
                "a.ticker,\n" +
                "a.tipo,\n" +
                "a.segmento,\n" +
                "c.quantidade,\n" +
                "c.estado,\n" +
                "a.preco,\n" +
                "a.taxa\n" +
                "FROM\n" +
                "sistema_bolsav.carteira c\n" +
                "JOIN\n" +
                "sistema_bolsav.ativo a ON c.id_ativo = a.id\n" +
                "WHERE\n" +
                "c.id_usuario = ?";

        PreparedStatement stmt = c.prepareStatement(sql);

        stmt.setInt(1, idUsuario);

        ResultSet rs = stmt.executeQuery();

        List<ativos> lista = new ArrayList<>();

        while (rs.next()) {
            ativos ativo = new ativos(
                    rs.getInt("id"),
                    rs.getString("ticker"),
                    rs.getString("tipo"),
                    rs.getString("segmento"),
                    rs.getInt("quantidade"),
                    rs.getString("estado"),
                    rs.getDouble("preco"),
                    rs.getInt("taxa")

            );
            lista.add(ativo);
        }


        return lista;
    }

    @Override
    public void excluir(ativos obj) throws SQLException, ClassNotFoundException {

        Connection c = conexcaoBD.getConexaoBD();
        String sql = "UPDATE `sistema_bolsav`.`ativo`\n" +
                "SET\n" +
                "`estado` ='desativado'\n" +
                "WHERE `id` = ?;";

        PreparedStatement stmt = c.prepareStatement(sql);
        stmt.setInt(1, obj.getId());
        stmt.execute();
    }

    public void excluirPoirid(int id_usuario, int id_ativo) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();
        String sql = "DELETE FROM `sistema_bolsav`.`carteira`\n" +
                "WHERE id_usuario = ? and id_ativo = ?;";
        PreparedStatement stmt = c.prepareStatement(sql);
        stmt.setInt(1, id_usuario);
        stmt.setInt(2, id_ativo);
        stmt.execute();
    }

    @Override
    public ativos consultar(Integer id) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();
        // SQL para buscar APENAS o ativo com o ID correspondente
        String sql = "SELECT * FROM sistema_bolsav.ativo WHERE id = ?";

        PreparedStatement stmt = c.prepareStatement(sql);
        stmt.setInt(1, id); // Define o valor do ID no placeholder (?)
        ResultSet rs = stmt.executeQuery();

        ativos ativo = null;

        // Se encontrou um resultado, cria o objeto ativo
        if (rs.next()) {
            ativo = new ativos(
                    rs.getInt("id"),
                    rs.getString("ticker"),
                    rs.getString("tipo"),
                    rs.getString("segmento"),
                    rs.getInt("quantidade"),
                    rs.getString("estado"),
                    rs.getDouble("preco"),
                    rs.getInt("taxa")
                        );
        }

        // **Importante:** Fechar recursos (rs, stmt, connection) é crucial aqui,
        // mas omitido para simplificação.

        return ativo;
    }



    @Override
    public List<ativos> consultarTodos() throws SQLException, ClassNotFoundException {
        Connection c =  conexcaoBD.getConexaoBD();
        String sql = "" +
                "SELECT `ativo`.`id`,\n" +
                "    `ativo`.`ticker`,\n" +
                "    `ativo`.`tipo`,\n" +
                "    `ativo`.`segmento`,\n" +
                "    `ativo`.`quantidade`,\n" +
                "    `ativo`.`estado`,\n" +
                "    `ativo`.`preco`,\n" +
                "    `ativo`.`taxa`\n" +
                "FROM `sistema_bolsav`.`ativo`;";

        PreparedStatement stmt = c.prepareStatement(sql);
        ResultSet rs = stmt.executeQuery();
        List<ativos> lista = new ArrayList<>();
        while (rs.next()) {
            ativos ativos = new ativos(
                    rs.getInt("id"),
                    rs.getString("ticker"),
                    rs.getString("tipo"),
                    rs.getString("segmento"),
                    rs.getInt("quantidade"),
                    rs.getString("estado"),
                    rs.getDouble("preco"),
                    rs.getInt("taxa")
            );
            lista.add(ativos);
        }

        return lista;
    }
}
