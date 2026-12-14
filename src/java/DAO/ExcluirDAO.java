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
public class ExcluirDAO {
    public void excluir(Livro c) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();
        PreparedStatement comando = con.prepareStatement("delete from livro where isbn=(?);");
        comando.setString(1, c.getISBN());
        comando.execute();
        con.close();
    }
}
