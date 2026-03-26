package biblioteca;

/**
 * Clase encargada de gestionar las operaciones del sistema de biblioteca.
 * 
 * Esta clase permite realizar operaciones sobre los libros almacenados
 * en un archivo de texto llamado "libros.txt". Cada libro se guarda en
 * una línea del archivo con los datos separados por comas.
 * 
 * Las operaciones disponibles son:
 * - Guardar libros
 * - Buscar libros por ISBN
 * - Modificar libros existentes
 * - Eliminar libros
 * - Listar todos los libros
 * 
 * La clase utiliza la API NIO de Java para manipular archivos de forma
 * eficiente mediante la clase Files y Path.
 * 
 * @author abigomez
 */

import java.nio.file.*;
import java.nio.charset.StandardCharsets;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class GestionBiblioteca {

    /**
     * Ruta del archivo donde se almacenan los libros.
     */
    Path archivo = Paths.get("libros.txt");


    /**
     * Guarda un nuevo libro en el archivo.
     * 
     * Los datos del libro se almacenan en una sola línea separados por comas.
     * Si el archivo no existe se crea automáticamente.
     * 
     * @param isbn Identificador único del libro
     * @param titulo Título del libro
     * @param autor Autor del libro
     * @param editorial Editorial del libro
     * @param anio Año de publicación
     * @throws IOException Si ocurre un error al escribir en el archivo
     */
    public void guardarLibro(String isbn, String titulo, String autor, String editorial, String anio) throws IOException {

        String registro = isbn + "," + titulo + "," + autor + "," + editorial + "," + anio;

        Files.write(
                archivo,
                (registro + System.lineSeparator()).getBytes(),
                StandardOpenOption.CREATE,
                StandardOpenOption.APPEND
        );
    }


    /**
     * Busca un libro en el archivo utilizando su ISBN.
     * 
     * Recorre cada línea del archivo y compara el ISBN almacenado
     * con el ISBN recibido como parámetro.
     * 
     * @param isbnBuscar ISBN del libro que se desea encontrar
     * @return Un arreglo con los datos del libro si se encuentra,
     *         o null si el libro no existe
     * @throws IOException Si ocurre un error al leer el archivo
     */
    public String[] buscarLibro(String isbnBuscar) throws IOException {

        if (!Files.exists(archivo)) {
            return null;
        }

        List<String> lineas = Files.readAllLines(archivo);

        for (String linea : lineas) {

            String datos[] = linea.split(",");

            if (datos[0].trim().equals(isbnBuscar.trim())){
                return datos;
            }
        }

        return null;
    }


    /**
     * Modifica la información de un libro existente.
     * 
     * El método lee todas las líneas del archivo, busca el libro
     * con el ISBN indicado y reemplaza sus datos por los nuevos.
     * Luego sobrescribe el archivo con la información actualizada.
     * 
     * @param isbn ISBN del libro a modificar
     * @param titulo Nuevo título del libro
     * @param autor Nuevo autor del libro
     * @param editorial Nueva editorial del libro
     * @param anio Nuevo año de publicación
     * @return true si el libro fue modificado, false si no se encontró
     * @throws IOException Si ocurre un error al leer o escribir el archivo
     */
    public boolean modificarLibro(String isbn, String titulo, String autor, String editorial, String anio) throws IOException {

        if (!Files.exists(archivo)) {
            return false;
        }

        List<String> lineas = Files.readAllLines(archivo);
        List<String> nuevas = new ArrayList<>();

        boolean encontrado = false;

        for (String linea : lineas) {

            String datos[] = linea.split(",");

            if (datos[0].trim().equals(isbn.trim())){

                String nuevoRegistro = isbn + "," + titulo + "," + autor + "," + editorial + "," + anio;
                nuevas.add(nuevoRegistro);

                encontrado = true;

            } else {

                nuevas.add(linea);
            }
        }

        Files.write(archivo, nuevas, StandardCharsets.UTF_8);

        return encontrado;
    }


    /**
     * Elimina un libro del archivo utilizando su ISBN.
     * 
     * El método recorre todas las líneas del archivo y copia
     * únicamente aquellas que no coincidan con el ISBN recibido.
     * Posteriormente sobrescribe el archivo con la nueva lista.
     * 
     * @param isbn ISBN del libro que se desea eliminar
     * @return true si el libro fue eliminado, false si no se encontró
     * @throws IOException Si ocurre un error al leer o escribir el archivo
     */
    public boolean eliminarLibro(String isbn) throws IOException {

        if (!Files.exists(archivo)) {
            return false;
        }

        List<String> lineas = Files.readAllLines(archivo);
        List<String> nuevas = new ArrayList<>();

        boolean eliminado = false;

        for (String linea : lineas) {

            String datos[] = linea.split(",",5);

            if (datos[0].trim().equals(isbn.trim())) {

                eliminado = true;

            } else {

                nuevas.add(linea);
            }
        }

        Files.write(archivo, nuevas, StandardCharsets.UTF_8);

        return eliminado;
    }


    /**
     * Obtiene la lista completa de libros almacenados.
     * 
     * Cada elemento de la lista corresponde a una línea del archivo,
     * es decir, un libro con sus datos separados por comas.
     * 
     * @return Lista de libros almacenados
     * @throws IOException Si ocurre un error al leer el archivo
     */
    public List<String> listarLibros() throws IOException {

        if (!Files.exists(archivo)) {
            return new ArrayList<>();
        }

        return Files.readAllLines(archivo);
    }

}