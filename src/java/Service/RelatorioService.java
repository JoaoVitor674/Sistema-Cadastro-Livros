package Service;

import Model.Livro;
import java.util.List;

public class RelatorioService {
    public String gerarRelatorioTxt(List<Livro> lista) {

        StringBuilder relatorio = new StringBuilder();

        relatorio.append("RELATÓRIO DE LIVROS\n");
        relatorio.append("========================\n\n");

        for (Livro c : lista) {
            relatorio.append("ISBN: ").append(c.getISBN()).append("\n");
            relatorio.append("Nome: ").append(c.getNome()).append("\n");
            relatorio.append("Autor: ").append(c.getAutor()).append("\n");
            relatorio.append("Gênero: ").append(c.getGenero()).append("\n");
            relatorio.append("Editora: ").append(c.getEditora()).append("\n");
            relatorio.append("Edição: ").append(c.getEdicao()).append("\n");
            relatorio.append("Idioma: ").append(c.getIdioma()).append("\n");
            relatorio.append("Preço: ").append(c.getPreco()).append("\n");
            relatorio.append("Páginas: ").append(c.getPagina()).append("\n");
            relatorio.append("Capa: ").append(c.getCapa()).append("\n");
            relatorio.append("----------------------------\n\n");
        }

        return relatorio.toString();
    }
}
