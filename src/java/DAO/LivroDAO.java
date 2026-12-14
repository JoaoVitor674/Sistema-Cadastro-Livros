package DAO;

import Model.Livro;
import Util.Conexao;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author João Vitor
 */
public class LivroDAO {
    public void Cadastrar(Livro c) throws ClassNotFoundException, SQLException{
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

    public void excluir(Livro c) throws ClassNotFoundException, SQLException {
        Connection con = Conexao.getConexao();
        PreparedStatement comando = con.prepareStatement("delete from livro where isbn=(?);");
        comando.setString(1, c.getISBN());
        comando.execute();
        con.close();
    }
}
