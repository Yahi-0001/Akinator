
package logica;

import modelo.*;
import datos.AkinatorDAO;
import java.util.*;

/* Utiliza distancia manhattan para encontrar la entidad seleccionada
* se utilizó bastante de la información de la siguiente página: W3Schools.com. (s. f.). https://www.w3schools.com/java/java_quiz.asp
* Se utilizó internet e un poco de IA para correciones leves cuando el codigo no compilaba, pero la información principal viene del
* código guía que nos dio la profesora.
* */

// Guardamos el camino que toma el akinator para poder calcular la distancia
public class MotorAkinator {
    private List<Entidad> candidatos;
    private List<Pregunta> preguntas;
    private Map<Integer, Integer> respuestasUsuario; // ID Pregunta -> 1 (Sí) o 0 (No)
    private int indicePregunta = 0;

    public MotorAkinator(int idDominio) {
        AkinatorDAO dao = new AkinatorDAO();
        // Cargamos todas las entidades del dominio y todas las preguntas
        this.candidatos = dao.listarEntidadesPorDominio(idDominio);
        this.preguntas = dao.listarPreguntas();
        this.respuestasUsuario = new HashMap<>();
    }

    // llama a servelet y pasa a la siguiente pregunta
    public void procesarRespuesta(int idPregunta, int respuesta) {
        respuestasUsuario.put(idPregunta, respuesta);
        indicePregunta++;
    }

    // seleccionamos un personaje y lo ponemos como lider temporal
    public Entidad obtenerMejorCandidato() {
        AkinatorDAO dao = new AkinatorDAO();
        Entidad mejorCandidato = null;
        int distanciaMinima = Integer.MAX_VALUE;

        for (Entidad entidad : candidatos) {
            int distanciaTotal = 0;

            // Obtenemos qué preguntas tiene marcadas como "SÍ" esta entidad en la BD
            List<Integer> preguntasAfirmativasBD = dao.obtenerEntidadesConPreguntaPorEntidad(entidad.getIdEn());

            for (Map.Entry<Integer, Integer> entrada : respuestasUsuario.entrySet()) {
                int idPregunta = entrada.getKey();
                int respuestaUser = entrada.getValue(); // 1 o 0

                // Lógica de "Solo Afirmativas" en la BD
                // Si la pregunta está en la BD, el valor real es 1, si no, es 0.
                int valorRealBD = preguntasAfirmativasBD.contains(idPregunta) ? 1 : 0;

                // Distancia Manhattan: |Valor Usuario - Valor Real BD|
                distanciaTotal += Math.abs(respuestaUser - valorRealBD);
            }

            /** Si nuestro usuario dice si |1-1| = 0 corresponde con el valor en la base de datos y se van sumando los resultados
             * dependiendo las preguntas que se sumen se comparan los valores de las entidades contra la distancia minima
             * si la entidad tiene una distancia menor a mi lider se vuelve el mejor candidato y se posiciona como el lider de mis
             * valores minimos y al final el mejor candidato es el que muestra.
             */

            if (distanciaTotal < distanciaMinima) {
                distanciaMinima = distanciaTotal;
                mejorCandidato = entidad;
            }
        }
        return mejorCandidato;
    }

    // se encarga de saber si ya paramos con las preguntas o seguimos
    public Pregunta getSiguientePregunta() {
        if (indicePregunta < preguntas.size()) {
            return preguntas.get(indicePregunta);
        }
        return null;
    }

    // Para el Servlet, Si llevamos suficientes preguntas y la distancia es 0, adivinamos
    public int getIndicePregunta() {
        return indicePregunta;
    }
}
