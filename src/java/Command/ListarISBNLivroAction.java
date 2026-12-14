package Command;

import DAO.ListarIsbnDAO;
import Model.Livro;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author vazjo
 */
public class ListarISBNLivroAction implements InterfaceCommand{
    @Override
    public void executar(HttpServletRequest request, HttpServletResponse response) throws Exception{
        ListarIsbnDAO listarIsbnDao = new ListarIsbnDAO();
        Livro l = new Livro.Builder()
                    .isbn(request.getParameter("txtisbn"))
                    .build();
        try {
            Livro cad = listarIsbnDao.listarById(l);
            if (cad == null) {
                request.setAttribute("msg", "Livro não encontrado");
            } else {
                request.setAttribute("msg", cad);
            }
        request.getRequestDispatcher("listaid.jsp").forward(request, response);
        } catch (ClassNotFoundException | SQLException ex) {
            request.setAttribute("msg", "Houve um erro ao tentar listar por ISBN, tente novamente.");
            request.getRequestDispatcher("erro.jsp").forward(request, response);
        } 
    }
}
