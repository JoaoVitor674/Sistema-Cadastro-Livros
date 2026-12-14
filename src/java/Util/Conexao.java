package Util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author João Vitor
 */
public class Conexao {
    public static Connection getConexao() throws ClassNotFoundException, SQLException {
        String DRIVER = "com.mysql.cj.jdbc.Driver";
        String URL = System.getenv("DB_URL_LIVROS");
        String USER = System.getenv("DB_USER");
        String PASSWORD = System.getenv("DB_PASSWORD");
        Class.forName(DRIVER);
        Connection con = DriverManager.getConnection(URL, USER, PASSWORD);
        return con;
    }
}
