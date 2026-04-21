
package modelo;

import java.io.Serializable;

public class Pregunta implements Serializable {
    private int idPre;
    private String texto;

    public Pregunta() {

    }

    public Pregunta(int idPre, String texto) {
        this.idPre = idPre;
        this.texto = texto;
    }

    public int getIdPre() {
        return idPre;
    }
    public void setIdPre(int idPre) {
        this.idPre = idPre;
    }

    public String getTexto() {
        return texto;
    }
    public void setTexto(String texto) {
        this.texto = texto;
    }
}
