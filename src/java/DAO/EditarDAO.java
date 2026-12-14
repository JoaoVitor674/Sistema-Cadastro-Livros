package DAO;

import Model.Livro;
import Util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

/**
 *
 * @author vazjo
 */
public class EditarDAO {
     public void editar(Livro c) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();
        PreparedStatement comando = con.prepareStatement("update livro set nome=?, autor=?, genero=?, editora=?, edicao=?, idioma=?, preco=?, pagina=?, capa=? where isbn= ?;");
        comando.setString(1, c.getNome());
        comando.setString(2, c.getAutor());
        comando.setString(3, c.getGenero());
        comando.setString(4, c.getEditora());
        comando.setString(5, c.getEdicao());
        comando.setString(6, c.getIdioma());
        comando.setString(7, c.getPreco());
        comando.setString(8, c.getPagina());
        comando.setString(9, c.getCapa());
        comando.setString(10, c.getISBN());
        comando.execute();
        con.close();
    }
}
