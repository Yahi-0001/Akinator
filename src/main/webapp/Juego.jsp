<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8" %>
<%@ page import="modelo.Pregunta" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Akinator - Jugando</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            background-color: #eeeeee;
            text-align: center;
            margin-top: 80px;
        }
        .cuadro-juego {
            background: white;
            border: 2px solid black;
            display: inline-block;
            padding: 40px;
            width: 400px;
        }
        .pregunta-texto {
            font-size: 24px;
            margin-bottom: 30px;
            font-weight: bold;
        }
        .botones {
            margin-top: 20px;
        }
        .btn {
            padding: 15px 30px;
            font-size: 18px;
            cursor: pointer;
            margin: 0 10px;
            border: 1px solid gray;
        }
        .btn-si { background-color: #ddffdd; }
        .btn-no { background-color: #ffdddd; }
        .footer { margin-top: 20px; font-size: 12px; color: gray; }
    </style>
</head>
<body>

    <div class="cuadro-juego">
        <%
            Pregunta preg = (Pregunta) request.getAttribute("pregunta");
            if (preg != null) {
        %>
            <p>Pregunta para ti:</p>
            <div class="pregunta-texto">¿<%= preg.getTexto() %>?</div>

            <form action="ServletAkinator" method="POST">
                <%-- Guardamos el ID de la pregunta para saber qué respondió el usuario --%>
                <input type="hidden" name="idPre" value="<%= preg.getIdPre() %>">
                <input type="hidden" name="accion" value="procesar">

                <div class="botones">
                    <button type="submit" name="res" value="1" class="btn btn-si">SÍ</button>
                    <button type="submit" name="res" value="0" class="btn btn-no">NO</button>
                </div>
            </form>
        <%
            } else {
        %>
            <p>Ya no hay preguntas.</p>
            <a href="Dominio.jsp">Intentar de nuevo</a>
        <% } %>

        <div class="footer">
            Calculando con Distancia Manhattan...
        </div>
    </div>

</body>
</html>