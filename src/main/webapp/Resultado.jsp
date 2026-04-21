<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="modelo.Entidad" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Akinator - Resultado</title>
    <style>
        body {
            font-family: "Courier New", Courier, monospace;
            background-color: #f4f4f4;
            text-align: center;
            margin-top: 100px;
        }
        .cuadro-resultado {
            background: white;
            border: 3px double black;
            display: inline-block;
            padding: 50px;
            width: 450px;
        }
        .texto-grande {
            font-size: 40px;
            color: #d35400;
            font-weight: bold;
            margin: 20px 0;
            border-bottom: 1px solid #ccc;
        }
        .btn-volver {
            background-color: #eee;
            padding: 10px 20px;
            text-decoration: none;
            color: black;
            border: 1px solid gray;
            margin: 10px;
            display: inline-block;
        }
        .btn-volver:hover { background-color: #ddd; }
    </style>
</head>
<body>

    <div class="cuadro-resultado">
        <h1>¡LO TENGO!</h1>
        <p>Después de analizar tus respuestas, creo que es:</p>

        <%
            Entidad ganador = (Entidad) request.getAttribute("ganador");
            if (ganador != null) {
        %>
            <div class="texto-grande">
                <%= ganador.getNombreEn() %>
            </div>
        <%
            } else {
        %>
            <p style="color: red;">No pude adivinar nada... tal vez me faltan datos.</p>
        <% } %>

        <div style="margin-top: 30px;">
            <a href="Dominio.jsp" class="btn-volver">Jugar otra vez</a>
            <br><br>
            <a href="index.jsp" class="btn-volver">Ir al inicio</a>
        </div>
    </div>

</body>
</html>