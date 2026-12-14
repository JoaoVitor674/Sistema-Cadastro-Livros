package Command;

import DAO.ExcluirDAO;
import Model.Livro;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author vazjo
 */
public class ExcluirLivroAction implements InterfaceCommand {
    
    @Override
    public void executar(HttpServletRequest request, HttpServletResponse response) throws Exception{
        ExcluirDAO excluirDao = new ExcluirDAO();
        Livro c = new Livro.Builder()
                    .isbn(request.getParameter("txtisbn"))
                    .build();
        try {
            excluirDao.excluir(c);
            request.setAttribute("msg", "Livro excluido com sucesso!");
            request.getRequestDispatcher("sucesso.jsp").forward(request, response);
        } catch (ClassNotFoundException | SQLException ex) {
            request.setAttribute("msg", "Houve um erro ao tentar excluir, tente novamente.");
            request.getRequestDispatcher("erro.jsp").forward(request, response);
        }
    }
}
