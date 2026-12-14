package Command;

import DAO.ListarIsbnDAO;
import Model.Livro;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author vazjo
 */
public class SimularPedidoAction implements InterfaceCommand{
    @Override
    public void executar(HttpServletRequest request, HttpServletResponse response){
        try {
            String isbn = request.getParameter("txtisbn");
            
            Livro livro = new Livro.Builder()
                    .isbn(isbn)
                    .build();
            
            ListarIsbnDAO listarIsbnDao = new ListarIsbnDAO();
            livro = listarIsbnDao.listarById(livro);
            if(livro == null){
                response.sendRedirect("index.html");
                return;
            }
            
            request.setAttribute("livro", livro);
            request.getRequestDispatcher("simularPedido.jsp").forward(request, response);
        } catch(ClassNotFoundException | SQLException | IOException | javax.servlet.ServletException ex){
            ex.printStackTrace();
        }
    }
}
