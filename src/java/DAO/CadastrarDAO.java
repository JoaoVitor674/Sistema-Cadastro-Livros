package DAO;

import Model.Livro;
import Util.Conexao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author vazjo
 */
public class CadastrarDAO{
    public void Cadastrar(Livro c) throws Exception{
        Connection con = Conexao.getConexao();
        PreparedStatement comando = con.prepareStatement("insert into livro(isbn,nome,autor,genero,editora,edicao,idioma,preco,pagina,capa) values (?,?,?,?,?,?,?,?,?,?);");
        comando.setString(1, c.getISBN());
        comando.setString(2, c.getNome());
        comando.setString(3, c.getAutor());
        comando.setString(4, c.getGenero());
        comando.setString(5, c.getEditora());
        comando.setString(6, c.getEdicao());
        comando.setString(7, c.getIdioma());
        comando.setString(8, c.getPreco());
        comando.setString(9, c.getPagina());
        comando.setString(10, c.getCapa());
        comando.execute();
        con.close();
    }
}
