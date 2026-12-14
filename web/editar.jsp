<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <link rel="stylesheet" href="Estilos/Style.css">
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Editar</title>
    </head>
    <body>
        <div class="geral">
            <header class="Titulo">
                <h1>Editar Livro</h1>
            </header>
            <div class="formu">
                <form action="CadastroServlet" method="post">
                    <input type="hidden" name="op" value="EditarLivroAction">
                    <div class="space">
                        <label>ISBN:</label> <input type="text" name="txtisbn" value="${livro.ISBN}" readonly>
                    </div>
                    <div class="space">
                        <label>Nome:</label> <input type="text" name="txtnome" value="${livro.nome}">
                    </div>
                    <div class="space">
                        <label>Autor:</label> <input type="text" name="txtautor" value="${livro.autor}">
                    </div>
                    <div class="space">
                        <label>Gênero:</label> <input type="text" name="txtgenero" value="${livro.genero}">
                    </div>
                    <div class="space">
                        <label>Editora:</label> <input type="text" name="txteditora" value="${livro.editora}">
                    </div>
                    <div class="space">
                        <label>Edição:</label><input type="text" name="txtedicao" value="${livro.edicao}">
                    </div>
                    <div class="space">
                        <label>Idioma:</label><input type="text" name="txtidioma" value="${livro.idioma}">
                    </div>
                    <div class="space">
                        <label>Preço:</label> <input type="text" name="txtpreco" value="${livro.preco}">
                    </div>
                    <div class="space">
                        <label>Páginas:</label> <input type="text" name="txtpagina" value="${livro.pagina}">
                    </div>
                    <div class="space">
                        <label>Capa:</label> <input type="text" name="txtcapa" value="${livro.capa}">
                    </div><br>
                    <button type="submit" class="cor">Salvar</button>                   
                </form>
                <button onclick="window.location.href='index.html'" class="cor">Voltar</button>
            </div>
        </div>
    </body>
</html>
