<%-- 
    Document   : cadastrar
    Created on : 5 de jul. de 2026, 14:30:55
    Author     : vazjo
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Cadastrar Livro</title>
        <link rel="stylesheet" href="Estilos/Style.css">
    </head>
    <body>
        <div class="geral">
            <header class="Titulo">
                <h1>Cadastrar Livros</h1>
            </header>
            <div class="formu">
                <form action="CadastroServlet" method="POST" accept-charset="UTF-8" style="display: inline;">
                    <div class="space">
                        <label>ISBN:</label>
                        <input type="text" name="txtisbn">
                    </div>
                    <div class="space">
                        <label>Nome do Livro:</label>
                        <input type="text" name="txtnome">
                    </div>
                    <div class="space">
                        <label>Autor:</label>
                        <input type="text" name="txtautor">
                    </div>
                    <div class="space">
                        <label>Gênero:</label>
                        <input type="text" name="txtgenero">
                    </div>
                    <div class="space">
                        <label>Editora:</label>
                        <input type="text" name="txteditora">
                    </div>
                    <div class="space">
                        <label>Edição:</label>
                        <input type="text" name="txtedicao">
                    </div>
                    <div class="space">
                        <label>Idioma:</label>
                        <input type="text" name="txtidioma">
                    </div>
                    <div class="space">
                        <label>Preço:</label>
                        <input type="text" name="txtpreco">
                    </div>
                    <div class="space">
                        <label>Nº de Paginas:</label>
                        <input type="text" name="txtpagina">
                    </div>
                    <div class="space">
                        <label>Tipo de Capa:</label>
                        <input type="text" name="txtcapa">
                    </div><br>
                    <button type="submit" name="op" value="CadastrarLivroAction" class="cor">
                        Cadastrar
                    </button>                   
                </form>
                <button onclick="history.back()" class="cor">Voltar</button>
            </div>
        </div>
    </body>
</html>
