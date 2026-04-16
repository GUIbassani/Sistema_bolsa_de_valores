package org.example.sistemaDAO;

import org.example.conectar.conexcaoBD;
import org.example.investimentos.ativos;
import org.example.user.investidor;
import org.example.user.usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class investidorDAO implements IgenericsDAO<investidor,Integer> , logar<investidor> {

    @Override
    public void inserir( investidor objeto) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();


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

        PreparedStatement pstm = c.prepareStatement(Sql, Statement.RETURN_GENERATED_KEYS);
        pstm.setString(1, objeto.getLogin());
        pstm.setString(2, objeto.getSenha());
        pstm.setString(3,objeto.getTipo_usuario());
        pstm.setString(4,objeto.getEmail());
        pstm.execute();


        ResultSet rs = pstm.getGeneratedKeys();
        if (rs.next()) {
            objeto.setId(rs.getInt(1)) ;
        }


        String sql = "INSERT INTO `sistema_bolsav`.`investidor`\n" +
                "(`id_usuario`)\n" +
                "VALUES\n" +
                "(?);\n";


        PreparedStatement ps = c.prepareStatement(sql);

        ps.setString(1, String.valueOf(objeto.getId()));
        ps.execute();

        String sqlcarteira = "INSERT INTO `sistema_bolsav`.`carteira`\n" +
                "(\n" +
                "`id_usuario`)\n" +
                "VALUES\n" +
                "(?\n);";
        PreparedStatement ps1 = c.prepareStatement(sqlcarteira);
        ps1.setString(1, String.valueOf(objeto.getId()));
        ps1.execute();


    }

    public static void main(String[]args) throws SQLException, ClassNotFoundException {

    }

    @Override
    public void atualizar(investidor obj) throws SQLException, ClassNotFoundException {

        Connection c = conexcaoBD.getConexaoBD();

        String sql = "UPDATE `sistema_bolsav`.`investidor`\n" +
                "SET\n" +
                "`senha` = md5(?),\n" +
                "`login` = ?\n" +
                "WHERE `id_investidor` = ?;";

        PreparedStatement ps = c.prepareStatement(sql);
        ps.setString(2, obj.getSenha());

        ps.setString(4,obj.getLogin());
        ps.setInt(5,obj.getId());


        ps.execute();



    }

    @Override
    public void excluir(investidor obj) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();

        String sql ="UPDATE `sistema_bolsav`.`investidor`\n" +
                "SET\n" +
                "`estado` = 'desativado'\n" +
                "WHERE `id_investidor` = ?;";

        PreparedStatement ps = c.prepareStatement(sql);
        ps.setInt(1, obj.getId());

        ps.execute();
    }

    @Override
    public  investidor consultar(Integer id) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();
        String sql = "SELECT \n" +
                "    usuario.id_usuario, \n" +
                "    usuario.login, \n" +
                "    usuario.senha, \n" +
                "    usuario.email, \n" +
                "    usuario.tipo_usuario, \n" +
                "    investidor.estado, \n" +
                "    investidor.saldo \n" +
                "FROM \n" +
                "usuario\n" +
                "INNER JOIN \n" +
                "investidor ON usuario.id_usuario = investidor.id_usuario \n" +
                "WHERE \n" +
                "usuario.id_usuario = ?;";

        PreparedStatement ps = c.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            investidor investidor = new investidor(
                    rs.getInt("id_usuario"),
                    rs.getString("login"),
                    rs.getString("email"),
                    rs.getString("senha"),
                    rs.getString("estado"),
                    rs.getString("tipo_usuario"),
                    rs.getInt("saldo")
            );
            return investidor;
        }
        else
        {
            return null;
        }



    }

    @Override
    public List<investidor> consultarTodos() throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();
        String sql = "SELECT \n" +
                "usuario.id_usuario, \n" +
                "usuario.login, \n" +
                "usuario.email, \n" +
                "usuario.senha, \n" +
                "usuario.tipo_usuario, \n" +
                "investidor.estado \n" +
                "FROM usuario\n" +
                "INNER JOIN \n" +
                "investidor ON usuario.id_usuario = investidor.id_usuario;";

        PreparedStatement ps = c.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();
        List<investidor> investidors = new ArrayList<>();
        while (rs.next()) {
            investidor investidor = new investidor(
                    rs.getInt("id_usuario"),
                    rs.getString("login"),
                    rs.getString("email"),
                    rs.getString("senha"),
                    rs.getString("estado"),
                    rs.getString("tipo_usuario"),
                    rs.getDouble("saldo")
            );
            investidors.add(investidor);
        }
        return investidors;
    }

    @Override
    public usuario logar(String login, String senha) throws SQLException, ClassNotFoundException {
        Connection c = conexcaoBD.getConexaoBD();
        String sql = """
                SELECT `usuario`.`id_usuario`,
                    `usuario`.`login`,
                    `usuario`.`senha`,
                    `usuario`.`tipo_usuario`,
                    `usuario`.`email`,
                    `usuario`.`estado`
                FROM `sistema_bolsav`.`usuario`
                where login = ? and senha = md5(?);""";
        PreparedStatement pst = c.prepareStatement(sql);
        pst.setString(1, login);
        pst.setString(2, senha);

        ResultSet rs = pst.executeQuery();

        if (rs.next()){
            usuario usu = new usuario(
                    rs.getInt("id_usuario"),
                    rs.getString("login"),
                    rs.getString("email"),
                    rs.getString("senha"),
                    rs.getString("tipo_usuario"),
                    rs.getString("estado")

            );
            return usu;

        }else{
            return null;
        }
    }

    @Override
    public void modificarSenha(int id, String senha) throws SQLException, ClassNotFoundException {

        Connection con = conexcaoBD.getConexaoBD();
        String sql = "UPDATE `sistema_bolsav`.`usuario`\n" +
                "SET\n" +
                "`senha` = md5(?)\n" +
                "WHERE `id_usuario` = ?;";

        PreparedStatement pst = con.prepareStatement(sql);
        pst.setString(1, senha);
        pst.setInt(2, id);
        pst.executeUpdate();
    }
}
