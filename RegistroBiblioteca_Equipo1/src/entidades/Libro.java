/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package entidades;

public class Libro extends Publicacion {
    private String autor;
    private String edicion;

    // Constructor vacío
    public Libro() {
    }

    // Constructor con parámetros
    public Libro(String isbn, String titulo, String editorial, String clasificacion,
                 String autor, String edicion) {
        super(isbn, titulo, editorial, clasificacion);
        this.autor = autor;
        this.edicion = edicion;
    }

    // Getter y Setter de autor
    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    // Getter y Setter de edicion
    public String getEdicion() {
        return edicion;
    }

    public void setEdicion(String edicion) {
        this.edicion = edicion;
    }

    // toString
    @Override
    public String toString() {
        return super.toString() + ", Autor: " + autor + ", Edición: " + edicion;
    }
}