package DAO;

import Model.Livro;
import Util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author vazjo
 */
public class ListarIsbnDAO {
    public Livro listarById(Livro c) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();
        PreparedStatement comando = con.prepareStatement("select * from livro where isbn = ?");
        comando.setString(1, c.getISBN());
        
        ResultSet rs = comando.executeQuery();
        Livro cad = null;
        if (rs.next()){
            cad = new Livro.Builder()
                    .isbn(rs.getString("isbn"))
                    .nome(rs.getString("nome"))
                    .autor(rs.getString("autor"))
                    .genero(rs.getString("genero"))
                    .editora(rs.getString("editora"))
                    .edicao(rs.getString("edicao"))
                    .idioma(rs.getString("idioma"))
                    .preco(rs.getString("preco"))
                    .pagina(rs.getString("pagina"))
                    .capa(rs.getString("capa"))
                    .build();
        }        
        return cad;
    }
}
