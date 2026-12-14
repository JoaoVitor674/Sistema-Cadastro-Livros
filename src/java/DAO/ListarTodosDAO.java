package DAO;

import Model.Livro;
import Util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author vazjo
 */
public class ListarTodosDAO {
    public List<Livro> listaTodos() throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();
        PreparedStatement comando = con.prepareStatement("select * from livro;");
        
        ResultSet rs = comando.executeQuery();
        List<Livro> lista = new ArrayList<>();
        while (rs.next()) {
            Livro c = new Livro.Builder()
                    .isbn(rs.getString("ISBN"))
                    .nome(rs.getString("Nome"))
                    .autor(rs.getString("Autor"))
                    .genero(rs.getString("Genero"))
                    .editora(rs.getString("Editora"))
                    .edicao(rs.getString("Edicao"))
                    .idioma(rs.getString("Idioma"))
                    .preco(rs.getString("Preco"))
                    .pagina(rs.getString("Pagina"))
                    .capa(rs.getString("Capa"))
                    .build();
            lista.add(c);
        }
        return lista;
    }
}
