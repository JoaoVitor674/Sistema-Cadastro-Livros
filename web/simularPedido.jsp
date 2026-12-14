<%-- 
    Document   : simularPedido
    Created on : 10 de jun. de 2026, 18:22:08
    Author     : vazjo
--%>
<%@page import="Model.Livro"%>

<%
    Livro livro = (Livro) request.getAttribute("livro");
%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Simular Pedido</title>
        <link rel="stylesheet" href="Estilos/Style.css">
    </head>
    <body>
        <div class="geral">
            <header class="Titulo">
                <h1>Simular Pedido</h1>
            </header>
            
            <form action="CadastroServlet" method="post">
                <div class="space">
                    <label>ISBN:</label>
                    <input type="text" name="txtisbn" value="<%= livro.getISBN() %>" readonly>
                </div>
                <div class="space">
                    <label>Nome:</label>
                    <input type="text" name="nome" value="<%= livro.getNome() %>" readonly>
                </div>
                <div class="space">
                    <label>Preço:</label>
                    <input type="text" name="preco" value="<%= livro.getPreco() %>" readonly>           
                </div>
                
                <input type="hidden" name="op" value="GerarRelatorioPedidoAction">
                <input type="hidden" name="txtisbn" value="<%= livro.getISBN() %>">
                
                <div class="space">
                    <label>
                        <input type="checkbox" name="frete">
                            Adicionar Frete (+15)
                    </label>
                </div>
                <div class="space">
                    <label>
                        <input type="checkbox" name="marcador">
                            Adicionar Marcador (+5)
                    </label>
                </div>
                <div class="space">
                    <label>
                        <input type="checkbox" name="desconto">
                            Aplicar Desconto (10%)
                    </label>
                </div>
                <br>
                <button type="submit" class="cor">
                    Gerar Relatório da Simulação
                </button>

            </form>
            <br>
            <button onclick="history.back()" class="cor">
                Voltar
            </button>
        </div>
    </body>
</html>
