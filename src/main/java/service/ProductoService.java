// Erick SANGUÑA, Ain Morales, Jesus Viera
// Fecha: 24/05/2024
package service;

import models.Producto;

import java.util.List;
import java.util.Optional;

/*
 * Interfaz que define el contrato para los servicios relacionados con productos.
 */
public interface ProductoService {

    /*
     * Obtiene una lista de todos los productos.
     *
     * @return una lista de objetos Producto.
     */
    List<Producto> listar();

    /*
     * Busca un producto por su identificador único.
     *
     * @param id el ID del producto a buscar.
     * @return un Optional que contiene el producto si se encuentra, o un Optional vacío si no.
     */
    Optional<Producto> porId(Long id);
}
