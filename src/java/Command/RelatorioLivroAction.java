package Command;

import DAO.ListarTodosDAO;
import Model.Livro;
import Service.RelatorioService;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author vazjo
 */
public class RelatorioLivroAction implements InterfaceCommand{
    
    @Override
    public void executar(HttpServletRequest request, HttpServletResponse response) throws Exception{
        ListarTodosDAO listarDao = new ListarTodosDAO();
        try {
            List<Livro> lista = listarDao.listaTodos();
                    
            RelatorioService service = new RelatorioService();
            String conteudo = service.gerarRelatorioTxt(lista);
                    
            SimpleDateFormat data = new SimpleDateFormat("dd-MM-yyyy_HH-mm");
            String arquivo = "Relatorio_" + data.format(new Date()) + ".txt";

            response.setContentType("text/plain");
            response.setCharacterEncoding("UTF-8");
            response.setHeader("Content-Disposition", "attachment; filename=" + arquivo);
            
            try(PrintWriter out = response.getWriter()){
                out.print(conteudo);
            }

        } catch (Exception ex) {
            request.setAttribute("msg", "Erro ao gerar relatório");
            request.getRequestDispatcher("erro.jsp").forward(request, response);
        }
    }
}
