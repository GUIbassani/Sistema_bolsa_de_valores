package org.example.conectar;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class conexcaoBD {
    public static Connection getConexaoBD()throws ClassNotFoundException , SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");
        return DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/sistema_bolsav?useSSL=false&serverTimezone=UTC",
                "root",
                "xdezerto200");
    }

    public static void main(String[]args) throws SQLException, ClassNotFoundException {
        Connection c = new conexcaoBD().getConexaoBD();

    }
}
