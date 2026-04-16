package org.example.sistemaDAO;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import org.example.conectar.conexcaoBD;
import org.example.user.carteira;

public class carteiraDAO implements IgenericsDAO<carteira, Integer>{


    @Override
    public void inserir(carteira objeto) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();

        String sql= "INSERT INTO `sistema_bolsav`.`carteira`\n" +
                "(`id_usuario`,\n" +
                "`id_ativo`,\n" +
                "`quantidade`,\n" +
                "`preco_medio`)\n" +
                "VALUES\n" +
                "(?,\n" +
                "?,\n" +
                "?,\n" +
                "?);";

        PreparedStatement ps = c.prepareStatement(sql);
        ps.setInt(1, objeto.getId_usuario());
        ps.setInt(2, objeto.getId_ativo());
        ps.setInt(3, objeto.getQuantidade());
        ps.setDouble(4, objeto.getPreco_medio());


        ps.execute();
    }

    public static void main(String[] args) throws SQLException, ClassNotFoundException {
        carteiraDAO dao = new carteiraDAO();

        carteira carteira = dao.consultar(3);

       System.out.println(carteira);
    }

    @Override
    public void atualizar(carteira obj) throws SQLException, ClassNotFoundException {

        Connection c = conexcaoBD.getConexaoBD();
        String sql = "UPDATE `sistema_bolsav`.`carteira`\n" +
                "SET\n" +
                "`id_usuario` = ?,\n" +
                "`id_ativo` = ?,\n" +
                "`quantidade` =?,\n" +
                "`preco_medio` =?,\n" +
                "`data_atualizacao` = ?\n" +
                "WHERE `id` =?;";

        PreparedStatement ps = c.prepareStatement(sql);

        ps.setInt(1, obj.getId_usuario());
        ps.setInt(2, obj.getId_ativo());
        ps.setInt(3, obj.getQuantidade());
        ps.setDouble(4, obj.getPreco_medio());
        ps.setDate(5, new Date(System.currentTimeMillis()));

        ps.execute();

    }

    @Override
    public void excluir(carteira obj) throws SQLException, ClassNotFoundException {

    }

    @Override
    public carteira consultar(Integer id) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();
        String sql = "SELECT `carteira`.`id_usuario`,\n" +
                "    `carteira`.`id_ativo`,\n" +
                "    `carteira`.`quantidade`,\n" +
                "    `carteira`.`data_compra`,\n" +
                "    `carteira`.`estado`,\n" +
                "    `carteira`.`preco`,\n" +
                "    `carteira`.`id_carteira`\n" +
                "FROM `sistema_bolsav`.`carteira`\n" +
                "where id_usuario = ?";
        PreparedStatement ps = c.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            carteira cartei = new carteira(
                    rs.getInt("id_ativo"),
                    rs.getInt("id_ativo"),
                    rs.getInt("quantidade"),
                    rs.getDouble("preco"),
                    rs.getInt("id_carteira")
            );
            return cartei;
        }
        return null;
    }

    @Override
    public List<carteira> consultarTodos() throws SQLException, ClassNotFoundException {
        return List.of();
    }
    public void excluirporID(int id_usuario,int id_ativo) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();

        String sql = "DELETE FROM `sistema_bolsav`.`carteira`\n" +
                "WHERE id_ativo = ? and id_usuario = ?";

        PreparedStatement ps = c.prepareStatement(sql);
        ps.setInt(1, id_ativo);
        ps.setInt(2, id_usuario);
        ps.execute();
    }

    public List<carteira> getDetentores(int idAtivo) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();

        String sql = "SELECT * "
                + "FROM sistema_bolsav.carteira "
                + "WHERE id_ativo = ? AND quantidade > 0";

        PreparedStatement ps = c.prepareStatement(sql);
        ps.setInt(1, idAtivo);

        ResultSet rs = ps.executeQuery();
        List<carteira> detentores = new ArrayList<>();

        while (rs.next()) {

            carteira item = new carteira(
                    rs.getInt("id_usuario"),
                    rs.getInt("id_ativo"),
                    rs.getInt("quantidade"),
                    rs.getDouble("preco"),
                    rs.getInt("id_carteira")
            );
            detentores.add(item);
        }

        return detentores;
    }


    public void quantidade_vendida(int quantidade, int id_ativo, int id_usuario) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();

        String sql = "UPDATE `sistema_bolsav`.`carteira`\n" +
                "SET `quantidade` = quantidade - ?\n" +
                "WHERE `id_ativo` = ? and id_usuario = ?;";

        PreparedStatement ps = c.prepareStatement(sql);
        ps.setInt(1, quantidade);
        ps.setInt(2, id_ativo);
        ps.setInt(3, id_usuario);
        ps.execute();

    }
}
