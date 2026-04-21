package controlador;

import datos.UsuarioDAO;
import modelo.Usuario;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

/* Con este servelet controlamos al usuario, bueno vemos quien entra al sistema
* y dar de alta usuarios
* */
@WebServlet("/ServletLogin")
public class ServletLogin extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Usamos un parámetro "accion" para saber si el usuario quiere entrar o registrarse
        String accion = request.getParameter("accion");
        UsuarioDAO uDao = new UsuarioDAO();

        if ("registrar".equals(accion)) {
            String nombre = request.getParameter("txtUsuario");
            String correo = request.getParameter("txtCorreo");
            String pass = request.getParameter("txtPass");

            Usuario nuevo = new Usuario(nombre, correo, pass);
            if (uDao.registrarUsuario(nuevo)) {
                response.sendRedirect("index.jsp?msg=registrado");
            } else {
                response.sendRedirect("Registro.jsp?error=1");
            }

        } else if ("login".equals(accion)) {
            String nombre = request.getParameter("txtUsuario");
            String pass = request.getParameter("txtPass");

            Usuario userValido = uDao.validarLogin(nombre, pass);

            if (userValido != null) {
                // Si es correcto, guardamos el usuario en la sesion
                HttpSession session = request.getSession();
                session.setAttribute("usuario", userValido);
                // Lo mandamos a elegir qué quiere jugar
                response.sendRedirect("Dominio.jsp");
            } else {
                // Si falló, regresa al index con error
                response.sendRedirect("index.jsp?error=auth");
            }
        }
    }
}