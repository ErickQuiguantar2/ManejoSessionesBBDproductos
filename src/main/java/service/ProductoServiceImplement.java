// Erick SANGUÑA, Ain Morales, Jesus Viera
// Fecha: 24/05/2024
package service;

import models.Producto;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

/*
 * Implementación del servicio de productos que utiliza datos en memoria.
 * Esta implementación es para fines de demostración y no accede a una base de datos.
 */
public class ProductoServiceImplement implements ProductoService {

    /*
     * Devuelve una lista fija de productos.
     *
     * @return una lista de objetos Producto.
     */
    @Override
    public List<Producto> listar() {
        // Crea y devuelve una lista de productos hardcodeada.
        return Arrays.asList(
                new Producto(1L, 1, LocalDate.now(), LocalDate.now(), "Notebook gama alta", 10, 175000, "notebook", "computacion"),
                new Producto(2L, 1, LocalDate.now(), LocalDate.now(), "Mesa escritorio", 20, 100000, "mesa escritorio", "oficina"),
                new Producto(3L, 1, LocalDate.now(), LocalDate.now(), "Teclado mecánico", 15, 40000, "teclado mecanico", "computacion")
        );
    }

    /*
     * Busca un producto por su ID en la lista de productos en memoria.
     *
     * @param id el ID del producto a buscar.
     * @return un Optional que contiene el producto si se encuentra, o un Optional vacío si no.
     */
    @Override
    public Optional<Producto> porId(Long id) {
        // Utiliza un stream para buscar en la lista de productos un producto con el ID coincidente.
        return listar().stream().filter(p -> p.getId().equals(id)).findAny();
    }
}
