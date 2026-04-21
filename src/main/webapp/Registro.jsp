<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="utf-8">
    <title>Akinator - Registro</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            text-align: center;
            margin-top: 50px;
            background-color: #eeeeee;
        }
        .cuadro-registro {
            background-color: white;
            border: 1px solid black;
            display: inline-block;
            padding: 30px;
            width: 300px;
        }
        input {
            margin-bottom: 15px;
            padding: 5px;
            width: 90%;
        }
        .boton-registrar {
            background-color: #f0f0f0;
            padding: 10px;
            width: 100%;
            cursor: pointer;
            border: 1px solid gray;
        }
        .error-texto { color: red; font-size: 14px; }
    </style>
</head>
<body>

    <div class="cuadro-registro">
        <h2>NUEVA CUENTA</h2>

        <%-- Error si el registro falla --%>
        <% if(request.getParameter("error") != null) { %>
            <p class="error-texto">Ese usuario ya existe, intenta otro.</p>
        <% } %>

        <form action="ServletLogin" method="POST">
            <input type="hidden" name="accion" value="registrar">

            <label>Nombre de Usuario:</label> <br>
            <input type="text" name="txtUsuario" required> <br>

            <label>Correo:</label> <br>
            <input type="email" name="txtCorreo" required> <br>

            <label>Contraseña:</label> <br>
            <input type="password" name="txtPass" required> <br>

            <input type="submit" value="REGISTRARME" class="boton-registrar">
        </form>

        <br>
        <p><a href="index.jsp">Regresar al Login</a></p>
    </div>

</body>
</html>