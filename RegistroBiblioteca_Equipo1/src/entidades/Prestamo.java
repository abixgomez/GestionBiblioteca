/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

/**
 *
 * @author armen
 */


import java.util.Date;

public class Prestamo {
    
    private Usuario usuario;
    private Publicacion publicacion;
    private Date fechaPrestamo;
    private int tiempoPrestamo;

    public Prestamo() {
    }

    public Prestamo(Usuario usuario, Publicacion publicacion, Date fechaPrestamo, int tiempoPrestamo) {
        this.usuario = usuario;
        this.publicacion = publicacion;
        this.fechaPrestamo = fechaPrestamo;
        this.tiempoPrestamo = tiempoPrestamo;
    }
    
    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Publicacion getPublicacion() {
        return publicacion;
    }

    public void setPublicacion(Publicacion publicacion) {
        this.publicacion = publicacion;
    }

    public Date getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(Date fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public int getTiempoPrestamo() {
        return tiempoPrestamo;
    }

    public void setTiempoPrestamo(int tiempoPrestamo) {
        this.tiempoPrestamo = tiempoPrestamo;
    }

    @Override
    public String toString() {
        return "Prestamo{" + "usuario=" + usuario + ", publicacion=" + publicacion + ", fechaPrestamo=" + fechaPrestamo + ", tiempoPrestamo=" + tiempoPrestamo + '}';
    }
}
