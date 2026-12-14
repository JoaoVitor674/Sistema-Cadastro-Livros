<%-- 
    Document   : relatorioPedido
    Created on : 10 de jun. de 2026, 22:05:32
    Author     : vazjo
--%>
<%@page import="Model.Livro"%>
<%@page import="Decorator.LivroComponent"%>
<%
    LivroComponent pedido = (LivroComponent) request.getAttribute("pedido");
    Livro livro = (Livro) request.getAttribute("livro");

    boolean frete = (Boolean) request.getAttribute("frete");
    boolean marcador = (Boolean) request.getAttribute("marcador");
    boolean desconto = (Boolean) request.getAttribute("desconto");
%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Relatorio do Pedido</title>
        <link rel="stylesheet" href="Estilos/Style.css">
    </head>
    <body>
         <div class="geral">
            <header class="Titulo">
                <h1>Relatório do Pedido</h1>
            </header>

            <h2>Dados do Livro</h2>
            
            <div class="space">
                <label>ISBN:</label>
                <input type="text" value="<%= livro.getISBN() %>" readonly>
            </div>
            <div class="space">
                <label>Nome:</label>
                <input type="text" value="<%= livro.getNome() %>" readonly>
            </div>
            <div class="space">
                <label>Autor:</label>
                <input type="text" value="<%= livro.getAutor() %>" readonly>           
            </div>
            <div class="space">
                <label>Preço Base:</label>
                <input type="text" value="<%= livro.getPreco() %>" readonly>           
            </div>

            <hr>

            <h2>Itens Selecionados</h2>

            <p>
                <strong>Frete:</strong>
                <%= frete ? "Sim" : "Não" %>
            </p>

            <p>
                <strong>Marcador:</strong>
                <%= marcador ? "Sim" : "Não" %>
            </p>

            <p>
                <strong>Desconto:</strong>
                <%= desconto ? "Sim" : "Não" %>
            </p>

            <hr>

            <h2>Resumo</h2>

            <p>
                Pedido simulado para o(s) seguinte(s) item(s)
                <strong><%= pedido.getDescricao() %></strong>
            </p>
            <hr>

            <h2>Valor Final</h2>

            <p>
                R$ <%= String.format("%.2f", pedido.getPrecoSimulado()) %>
            </p>

            <button onclick="window.print()" class="cor">
                Imprimir Relatório
            </button>

            <button onclick="history.back()" class="cor">
                Voltar
            </button>
        </div>
    </body>
</html>
