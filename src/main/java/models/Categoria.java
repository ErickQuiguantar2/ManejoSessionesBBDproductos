// Erick SANGUÑA, Ain Morales, Jesus Viera
// Fecha: 24/05/2024
package models;

/*
 * Clase que representa una categoría de productos.
 */
public class Categoria {

    // Identificador único de la categoría.
    private Long id;
    // Nombre de la categoría.
    private String nombre;
    // Descripción de la categoría.
    private String descripcion;
    // Estado de la categoría (ej. activa, inactiva).
    private int estado;

    /*
     * Constructor por defecto.
     */
    public Categoria() {}

    /*
     * Constructor con todos los parámetros.
     *
     * @param id          el identificador de la categoría.
     * @param estado      el estado de la categoría.
     * @param descripcion la descripción de la categoría.
     * @param nombre      el nombre de la categoría.
     */
    public Categoria(Long id, int estado, String descripcion, String nombre) {
        this.id = id;
        this.estado = estado;
        this.descripcion = descripcion;
        this.nombre = nombre;
    }

    // Getters y Setters para los atributos de la clase.

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public int getEstado() { return estado; }
    public void setEstado(int estado) { this.estado = estado; }
}
