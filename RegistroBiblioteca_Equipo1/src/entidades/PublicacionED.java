/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

import java.util.Objects;

/**
 *
 * @author abigomez
 */
public class PublicacionED {
    private Publicacion publicacion;
    private int existencia;
    private int disponibilidad;
    
    public PublicacionED(PublicacionED publicacionED){
        this.publicacion.isbn = publicacionED.publicacion.isbn;
    }
    
    public PublicacionED(Publicacion publicacion, int existencia, int disponibilidad){
        this.publicacion.isbn = publicacion.isbn;
        this.existencia = existencia;
        this.disponibilidad = disponibilidad;
    }
    
    public PublicacionED(){}

    public Publicacion getPublicacion() {
        return publicacion;
    }

    public void setPublicacion(Publicacion publicacion) {
        this.publicacion = publicacion;
    }

    public int getExistencia() {
        return existencia;
    }

    public void setExistencia(int existencia) {
        this.existencia = existencia;
    }

    public int getDisponibilidad() {
        return disponibilidad;
    }

    public void setDisponibilidad(int disponibilidad) {
        this.disponibilidad = disponibilidad;
    }

    @Override
    public int hashCode() {
        int hash = 7;
        return hash;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        final PublicacionED other = (PublicacionED) obj;
        if (this.publicacion.isbn != other.publicacion.isbn) {
            return false;
        }
        return Objects.equals(this.publicacion, other.publicacion);
    }

    @Override
    public String toString() {
        return "PublicacionED{" + "publicacion=" + publicacion + ", existencia=" + existencia + ", disponibilidad=" + disponibilidad + '}';
    }
            
}
