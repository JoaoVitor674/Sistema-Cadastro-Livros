package Command;

import DAO.CadastrarDAO;
import Model.Livro;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author vazjo
 */
public class CadastrarLivroAction implements InterfaceCommand {
    
    @Override
    public void executar(HttpServletRequest request, HttpServletResponse response) throws Exception{
        CadastrarDAO cadDao = new CadastrarDAO();
        Livro l = new Livro.Builder()
                    .isbn(request.getParameter("txtisbn"))
                    .nome(request.getParameter("txtnome"))
                    .autor(request.getParameter("txtautor"))
                    .genero(request.getParameter("txtgenero"))
                    .editora(request.getParameter("txteditora"))
                    .edicao(request.getParameter("txtedicao"))
                    .idioma(request.getParameter("txtidioma"))
                    .preco(request.getParameter("txtpreco"))
                    .pagina(request.getParameter("txtpagina"))
                    .capa(request.getParameter("txtcapa"))
                    .build();
        try {
            cadDao.Cadastrar(l);
            request.setAttribute("msg", "Cadastro de livro realizado com sucesso!");
            request.getRequestDispatcher("sucesso.jsp").forward(request, response);
        } catch (ClassNotFoundException | SQLException ex) {
            request.setAttribute("msg", ex.getMessage());
            request.getRequestDispatcher("erro.jsp").forward(request, response);
            System.out.println("Erro: " + ex.getMessage());
        }
    }
}
