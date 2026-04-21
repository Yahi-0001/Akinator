package modelo;

import java.io.Serializable;

/*este paquete se encarga de pasar las tablas de la base de datos a objetos
* para poder manejar mejor los datos esto me puede ayudar para la implementación
* del modelo.
* */
public class Entidad implements Serializable {
    private int idEn;
    private String nombreEn;
    private int rDo; // Relación con el ID del Dominio

    public Entidad() {

    }

    public Entidad(int idEn, String nombreEn, int rDo) {
        this.idEn = idEn;
        this.nombreEn = nombreEn;
        this.rDo = rDo;
    }

    public int getIdEn() {
        return idEn;
    }
    public void setIdEn(int idEn) {
        this.idEn = idEn;
    }

    public String getNombreEn() {
        return nombreEn;
    }
    public void setNombreEn(String nombreEn) {
        this.nombreEn = nombreEn;
    }

    public int getrDo() {
        return rDo;
    }
    public void setrDo(int rDo) {
        this.rDo = rDo;
    }
}