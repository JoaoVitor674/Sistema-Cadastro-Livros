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
public class BotaoEditarAction implements InterfaceCommand{
    @Override
    public void executar(HttpServletRequest request, HttpServletResponse response) throws Exception{
        ListarIsbnDAO listarIsbnDao = new ListarIsbnDAO();
        String isbn = request.getParameter("txtisbn");

        Livro l = new Livro.Builder()
                    .isbn(isbn)
                    .build();
                
        try{
            Livro livro = listarIsbnDao.listarById(l);

            request.setAttribute("livro", livro);
            request.getRequestDispatcher("editar.jsp").forward(request, response);
                    
        } catch(ClassNotFoundException | SQLException ex) {
            request.setAttribute("msg", "Erro ao buscar livro");
            request.getRequestDispatcher("erro.jsp").forward(request, response);
        }
    }
}
