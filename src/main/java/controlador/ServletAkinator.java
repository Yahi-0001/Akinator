package controlador;

import logica.MotorAkinator;
import modelo.Pregunta;
import modelo.Entidad;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

//Para tomcat convirtiendolo en un servidor de java
@WebServlet("/ServletAkinator")
public class ServletAkinator extends HttpServlet {
    private static final long serialVersionUID = 1L;

    // Recibimos datos
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        MotorAkinator motor = (MotorAkinator) session.getAttribute("motor");

        //iniciamos con el juego, vemos si hay juegos, convertimos a texto el id
        // mandamos a llamar al motor del akinator y guardamos
        if (motor == null) {
            String idDoStr = request.getParameter("idDo");
            if(idDoStr != null) {
                int idDominio = Integer.parseInt(idDoStr);
                motor = new MotorAkinator(idDominio);
                session.setAttribute("motor", motor);
            } else {
                response.sendRedirect("index.jsp"); // Seguridad por si entran directo
                return;
            }
        }
        //si ya existia el motor es que el usuario ya hania jugado
        // se toma el id de la pregunta y el valor y el motor hace los calculos
        else {
            String respuestaStr = request.getParameter("res");
            String idPreguntaStr = request.getParameter("idPre");

            if (respuestaStr != null && idPreguntaStr != null) {
                int idPre = Integer.parseInt(idPreguntaStr);
                int res = Integer.parseInt(respuestaStr);
                motor.procesarRespuesta(idPre, res);
            }
        }

        // En Manhattan, adivinamos si llevamos suficientes preguntas
        // al llegar a las 10 preguntas buscamos al ganador que es la entidad con menor distancia
        // o si ya no hay más preguntas disponibles.

        Pregunta siguiente = motor.getSiguientePregunta();

        if (motor.getIndicePregunta() >= 10 || siguiente == null) {
            // Buscamos el que tenga la distancia más corta
            Entidad ganador = motor.obtenerMejorCandidato();
            request.setAttribute("ganador", ganador);

            // Limpiamos el motor de la sesión para que puedan jugar de nuevo
            session.removeAttribute("motor");
            request.getRequestDispatcher("Resultado.jsp").forward(request, response);
        } else {
            // Seguimos preguntando
            request.setAttribute("pregunta", siguiente);
            request.getRequestDispatcher("Juego.jsp").forward(request, response);
        }
    }

    //reiniciamos el juego
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getSession().removeAttribute("motor");
        response.sendRedirect("index.jsp");
    }
}
/* Creamos este servelet para poder controlar o regular las respuetas del usuario
*  si el juego sigue o termina y manda a los archivos jsp
*
* Referencia para los servlets, considerando tambien el ejemplo de la maestra:
* Tomcat’s Java servlet examples explained. (s. f.). https://www3.ntu.edu.sg/home/ehchua/programming/java/JavaServletExamples.html
* */