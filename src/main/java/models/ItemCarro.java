// Erick SANGUÑA, Ain Morales, Jesus Viera
// Fecha: 24/05/2024
package models;

import java.util.Objects;

/*
 * Clase que representa un ítem dentro del carro de compras.
 * Contiene un producto y la cantidad de ese producto.
 */
public class ItemCarro {
    // Cantidad del producto en el carro.
    private int cantidad;
    // El producto que se encuentra en el carro.
    private Producto producto;

    /*
     * Constructor para crear un nuevo ítem en el carro.
     *
     * @param cantidad la cantidad del producto.
     * @param producto el producto a añadir.
     */
    public ItemCarro(int cantidad, Producto producto) {
        this.cantidad = cantidad;
        this.producto = producto;
    }

    // Getters y Setters para los atributos de la clase.

    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }

    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }

    /*
     * Compara si dos objetos ItemCarro son iguales basándose en el ID del producto.
     *
     * @param o el objeto a comparar.
     * @return true si los productos son los mismos, false en caso contrario.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        ItemCarro that = (ItemCarro) o;
        // Dos ítems son iguales si sus productos tienen el mismo ID.
        return Objects.equals(producto.getId(), that.producto.getId());
    }

    /*
     * Calcula el subtotal para este ítem del carro.
     *
     * @return el resultado de multiplicar la cantidad por el precio del producto.
     */
    public double getSubtotal() {
        return cantidad * producto.getPrecio();
    }
}
