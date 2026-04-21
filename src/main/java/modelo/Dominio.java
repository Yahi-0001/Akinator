package modelo;


import java.io.Serializable;

/* Convertimos dominio en un objeto, serializable para desarmar este objeto
* lo de serializable si fue con ayuda de la IA
* */
public class Dominio implements Serializable {
    private int idDo;//ID del dominio
    private String nombreDo;// Nombre del dominio

    public Dominio() {

    }

    //Constructor de los dominios
    public Dominio(int idDo, String nombreDo) {
        this.idDo = idDo;
        this.nombreDo = nombreDo;
    }

    //encapsulamiento getters = leer y setters = cambiar
    public int getIdDo() {
        return idDo;
    }
    public void setIdDo(int idDo) {
        this.idDo = idDo;
    }

    public String getNombreDo() {
        return nombreDo;
    }
    public void setNombreDo(String nombreDo) {
        this.nombreDo = nombreDo;
    }
}