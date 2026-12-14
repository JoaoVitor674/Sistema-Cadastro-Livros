<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="pt-br">
    <head>
        <meta http-equiv="Content-Type" content="text/html">
        <meta charset="UTF-8">
        <title>Sucesso</title>
        <link rel="stylesheet" href="Estilos/Style.css">
    </head>
    <body>
        <div class="geral">
            <h1><%String msg = (String) request.getAttribute("msg");%></h1>
            <h1>Sucesso</h1>
            <label><%out.println(msg);%></label><br><br>
            <button onclick="history.back()" class="cor">Voltar</button>
        </div>
    </body>
</html>
