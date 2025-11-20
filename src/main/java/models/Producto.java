// Erick SANGUÑA, Ain Morales, Jesus Viera
// Fecha: 24/05/2024
package models;

import java.time.LocalDate;

/*
 * Clase que representa un producto en el sistema.
 */
public class Producto {

    // Identificador único del producto.
    private Long id;
    // Nombre del producto.
    private String nombre;
    // Categoría a la que pertenece el producto.
    private Categoria categoria;
    // Precio del producto.
    private double precio;
    // Cantidad de stock disponible.
    private int stock;
    // Descripción del producto.
    private String descripcion;
    // Fecha de elaboración del producto.
    private LocalDate fechaElaboracion;
    // Fecha de caducidad del producto.
    private LocalDate fechaCaducidad;
    // Condición del producto (ej. nuevo, usado).
    private int condicion;

    /*
     * Constructor por defecto.
     */
    public Producto() {}

    /*
     * Constructor con todos los parámetros.
     *
     * @param id               el identificador del producto.
     * @param condicion        la condición del producto.
     * @param fechaCaducidad   la fecha de caducidad.
     * @param fechaElaboracion la fecha de elaboración.
     * @param descripcion      la descripción del producto.
     * @param stock            la cantidad en stock.
     * @param precio           el precio del producto.
     * @param nombre           el nombre del producto.
     * @param tipo             el nombre de la categoría del producto.
     */
    public Producto(Long id, int condicion, LocalDate fechaCaducidad, LocalDate fechaElaboracion,
                    String descripcion, int stock, double precio, String nombre, String tipo) {

        this.id = id;
        this.condicion = condicion;

        // Crea y asigna la categoría del producto.
        Categoria categoria = new Categoria();
        categoria.setNombre(tipo);
        this.categoria = categoria;

        this.fechaCaducidad = fechaCaducidad;
        this.fechaElaboracion = fechaElaboracion;
        this.descripcion = descripcion;
        this.stock = stock;
        this.precio = precio;
        this.nombre = nombre;
    }

    // Getters y Setters para los atributos de la clase.

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public int getCondicion() { return condicion; }
    public void setCondicion(int condicion) { this.condicion = condicion; }

    public LocalDate getFechaCaducidad() { return fechaCaducidad; }
    public void setFechaCaducidad(LocalDate fechaCaducidad) { this.fechaCaducidad = fechaCaducidad; }

    public LocalDate getFechaElaboracion() { return fechaElaboracion; }
    public void setFechaElaboracion(LocalDate fechaElaboracion) { this.fechaElaboracion = fechaElaboracion; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }

    public double getPrecio() { return precio; }
    public void setPrecio(double precio) { this.precio = precio; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }
}
