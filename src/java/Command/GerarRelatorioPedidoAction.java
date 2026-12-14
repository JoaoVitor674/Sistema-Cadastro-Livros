package Command;

import DAO.ListarIsbnDAO;
import Decorator.DescontoDecorator;
import Decorator.FreteDecorator;
import Decorator.LivroComponent;
import Decorator.MarcadorDecorator;
import Model.Livro;
import java.io.IOException;
import java.sql.SQLException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author vazjo
 */
public class GerarRelatorioPedidoAction implements InterfaceCommand{
    @Override
    public void executar(HttpServletRequest request,HttpServletResponse response) throws Exception{
        try{
        String isbn = request.getParameter("txtisbn");
        
        //Recebe os checkboxes
        boolean frete = request.getParameter("frete") != null;
        boolean marcador = request.getParameter("marcador") != null;
        boolean desconto = request.getParameter("desconto") != null;
        
        //Buscar o livro
        Livro livro = new Livro.Builder()
                    .isbn(isbn)
                    .build();

        ListarIsbnDAO listarIsbnDao = new ListarIsbnDAO();
        livro = listarIsbnDao.listarById(livro);
        
        LivroComponent pedido = livro;

        if (frete) {
            pedido = new FreteDecorator(pedido);
        }

        if (marcador) {
            pedido = new MarcadorDecorator(pedido);
        }

        if (desconto) {
            pedido = new DescontoDecorator(pedido);
        }
               
        //Enviar ao JSP
        request.setAttribute("livro", livro);
        request.setAttribute("frete", frete);
        request.setAttribute("marcador", marcador);
        request.setAttribute("desconto", desconto);
        request.setAttribute("pedido", pedido);
        request.getRequestDispatcher("relatorioPedido.jsp").forward(request, response);
        } catch(Exception ex){
            ex.printStackTrace();
            request.setAttribute("msg", ex.getMessage());
            request.getRequestDispatcher("erro.jsp").forward(request, response);
        }
    }
}
