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
public class Publicacion {
    protected String isbn;
    protected String titulo;
    protected String editorial;
    protected String clasificacion;
    
    
    public Publicacion(Publicacion p){
        this.isbn = p.isbn;
        this.titulo = p.titulo;
        this.editorial = p.editorial;
        this.clasificacion = p.clasificacion;
    }  
    
    public Publicacion(String isbn, String titulo, String editorial, String clasificacion){
        this.isbn = isbn;
        this.titulo = titulo;
        this.editorial = editorial;
        this.clasificacion = clasificacion;
    }
    
    public Publicacion(){}

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getEditorial() {
        return editorial;
    }

    public void setEditorial(String editorial) {
        this.editorial = editorial;
    }

    public String getClasificacion() {
        return clasificacion;
    }

    public void setClasificacion(String clasificacion) {
        this.clasificacion = clasificacion;
    }
    
    
    @Override
    public int hashCode() {
        int hash = 3;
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
        final Publicacion other = (Publicacion) obj;
        return Objects.equals(this.isbn, other.isbn);
    }

    @Override
    public String toString() {
        return "Publicacion{" + "isbn=" + isbn + ", titulo=" + titulo + ", editorial=" + editorial + ", clasificacion=" + clasificacion + '}';
    }
    
    
}
