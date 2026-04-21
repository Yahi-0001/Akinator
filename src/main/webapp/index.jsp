<%@ page language="java" contentType="text/html; charset=utf-8" pageEncoding="utf-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Akinator - Login</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            text-align: center;
            margin-top: 100px;
            background-color: #eeeeee;
        }
        .caja {
            background-color: white;
            border: 1px solid black;
            display: inline-block;
            padding: 20px;
        }
        input {
            margin: 10px;
            padding: 5px;
        }
        .btn {
            padding: 5px 20px;
            cursor: pointer;
        }
        .error { color: red; }
        .exito { color: green; }
    </style>
</head>
<body>

    <div class="caja">
        <h1>LOGIN AKINATOR</h1>

        <%-- Mensajes sencillos --%>
        <% if(request.getParameter("error") != null) { %>
            <p class="error">Usuario o clave mal escrita</p>
        <% } %>
        <% if(request.getParameter("msg") != null) { %>
            <p class="exito">Ya te registraste, ahora entra</p>
        <% } %>

        <form action="ServletLogin" method="POST">
            <input type="hidden" name="accion" value="login">

            <label>Usuario:</label> <br>
            <input type="text" name="txtUsuario" required> <br>

            <label>Contraseña:</label> <br>
            <input type="password" name="txtPass" required> <br>

            <input type="submit" value="ENTRAR" class="btn">
        </form>

        <br>
        <a href="Registro.jsp">Crear una cuenta</a>
    </div>

</body>
</html>