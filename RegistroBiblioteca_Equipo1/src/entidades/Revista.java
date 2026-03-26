/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import java.util.Date;

public class Revista extends Publicacion {
    private String periodicidad;
    private Date fecha;

    // Constructor vacío
    public Revista() {
    }

    // Constructor con parámetros
    public Revista(String isbn, String titulo, String editorial, String clasificacion,
                   String periodicidad, Date fecha) {
        super(isbn, titulo, editorial, clasificacion);
        this.periodicidad = periodicidad;
        this.fecha = fecha;
    }

    // Getter y Setter de periodicidad
    public String getPeriodicidad() {
        return periodicidad;
    }

    public void setPeriodicidad(String periodicidad) {
        this.periodicidad = periodicidad;
    }

    // Getter y Setter de fecha
    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    // toString
    @Override
    public String toString() {
        return super.toString() + ", Periodicidad: " + periodicidad + ", Fecha: " + fecha;
    }
}
