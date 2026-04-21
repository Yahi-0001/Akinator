<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="modelo.*, datos.AkinatorDAO, java.util.List" %>
<!DOCTYPE html>
<html>
<head>
    <title>Akinator - Categorías</title>
    <style>
        body {
        font-family:Arial; /* tipografia */
        text-align: center; /* centrar elementos */
        background-color: #eee; /* fondo */
        margin-top: 50px; } /* margen */

        /* diseño de la caja*/
        .caja {
        background: white; /* fondo blanco */
        border: 1px solid black; /* borde */
        display: inline-block; /* centrado */
        padding: 20px; /* espacio interno */
        width: 350px; } /* ancho */

        .opcion {
        margin: 15px 0;
        text-align: left;
        padding-left: 30px; }

        input[type="submit"] { padding: 10px; cursor: pointer; width: 100%; background: #f0f0f0; border: 1px solid #999; }
    </style>
</head>
<body>
    <div class="caja">
        <h2>Elige una Categoría</h2>

        <form action="ServletAkinator" method="POST">
            <input type="hidden" name="accion" value="inicio">

            <%
                try {
                    AkinatorDAO dao = new AkinatorDAO();
                    List<Dominio> lista = dao.listarDominios();
                    if(lista.isEmpty()) {
                        out.print("<p style='color:red;'>No hay categorías en la base de datos.</p>");
                    }
                    for(Dominio d : lista) {
            %>
                <div class="opcion">
                    <input type="radio" name="idDo" value="<%= d.getIdDo() %>" required>
                    <%= d.getNombreDo() %>
                </div>
            <%
                    }
                } catch(Exception e) {
                    out.print("Error al cargar: " + e.getMessage());
                }
            %>

            <input type="submit" value="¡A JUGAR!">
        </form>
    </div>
</body>
</html>