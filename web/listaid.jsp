<%@page import="Model.Livro"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-br">
    <head>        
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lista ID</title>
        <link rel="stylesheet" href="Estilos/Style.css">
    </head>
    <body>
        <div class="divlistas">
            <header class="Titulo">  
                <h1>Lista de Livros</h1>
            </header><br>
            <table>
                <thead>
                    <tr>
                        <th>ISBN</th>
                        <th>Nome do Livro</th>
                        <th>Autor</th>
                        <th>Gênero</th>
                        <th>Editora</th>
                        <th>Edição</th>
                        <th>Idioma</th>
                        <th>Preço</th>
                        <th>Nº de Paginas</th>
                        <th>Tipo de Capa</th>
                        <th>Excluir</th>
                        <th>Editar</th>
                    </tr>
                </thead>
                <tbody>
                    <%
                        Livro l = (Livro) request.getAttribute("msg");
                        if (l != null) {
                    %>
                    <tr>
                        <td><%= l.getISBN()%></td>
                        <td><%= l.getNome()%></td>
                        <td><%= l.getAutor()%></td>
                        <td><%= l.getGenero()%></td>
                        <td><%= l.getEditora()%></td>
                        <td><%= l.getEdicao()%></td>
                        <td><%= l.getIdioma()%></td>
                        <td><%= l.getPreco()%></td>
                        <td><%= l.getPagina()%></td>
                        <td><%= l.getCapa()%></td>
                        <td>
                            <!-- EXCLUIR -->
                            <form action="CadastroServlet" method="post" style="display:inline;">
                                <input type="hidden" name="op" value="ExcluirLivroAction">
                                <input type="hidden" name="txtisbn" value="<%= l.getISBN() %>">
                                <button type="submit" onclick="return confirm('Tem certeza que deseja excluir?');" style="background:none;border:none;">
                                    <img src="Estilos/Imagens/icons8-delete-48.png" width="40" height="40">
                                </button>
                            </form>
                        </td>
                        <td>
                            <!-- EDITAR -->
                            <form action="CadastroServlet" method="get" style="display:inline;">
                                <input type="hidden" name="op" value="BotaoEditarAction">
                                <input type="hidden" name="txtisbn" value="<%= l.getISBN() %>">
                                <button type="submit" style="background:none;border:none;">
                                    <img src="Estilos/Imagens/icons8-edit-48.png" width="40" height="40">
                                </button>
                            </form>
                        </td>
                    </tr>
                    <%
                        } else {
                    %>
                    <tr>
                        <td>
                            Nenhum livro encontrado para esse ISBN
                        </td>
                    </tr>
                    <%
                        }
                    %>
                </tbody>
            </table><br>
            <button onclick="history.back()" class="cor">Voltar</button>
        </div>
    </body>
</html>
