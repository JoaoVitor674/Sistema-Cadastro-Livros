package Command;

import DAO.ListarTodosDAO;
import Model.Livro;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author vazjo
 */
public class ListarTodosLivroAction implements InterfaceCommand{
    
    @Override
    public void executar(HttpServletRequest request, HttpServletResponse response) throws Exception{
        try {
            ListarTodosDAO listarDao = new ListarTodosDAO();
            List<Livro> lista = listarDao.listaTodos();
            request.setAttribute("Cadastro", lista);
            request.getRequestDispatcher("lista.jsp").forward(request, response);
        } catch (ClassNotFoundException | SQLException ex) {
            request.setAttribute("msg", "Houve um erro ao tentar listar, tente novamente.");
            request.getRequestDispatcher("erro.jsp").forward(request, response);
        }
    }
}
