// Erick SANGUÑA, Ain Morales, Jesus Viera
// Fecha: 24/05/2024
package models;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/*
 * Clase que representa el carro de compras completo.
 * Contiene una lista de ítems (productos y cantidades).
 */
public class DetalleCarro {

    // Lista de ítems que componen el carro de compras.
    private List<ItemCarro> items;

    /*
     * Constructor que inicializa la lista de ítems del carro.
     */
    public DetalleCarro() {
        this.items = new ArrayList<>();
    }

    /*
     * Añade un ítem al carro.
     * Si el producto ya existe en el carro, incrementa su cantidad.
     * Si no existe, lo añade a la lista.
     *
     * @param itemCarro el ítem a añadir o actualizar.
     */
    public void addItemCarro(ItemCarro itemCarro) {
        // Comprueba si el ítem ya está en la lista (basado en el metodo equals de ItemCarro).
        if (items.contains(itemCarro)) {
            // Si ya existe, busca el ítem existente para actualizar la cantidad.
            Optional<ItemCarro> optional = items.stream()
                    .filter(i -> i.equals(itemCarro))
                    .findAny();
            // Si se encuentra, incrementa la cantidad.
            if (optional.isPresent()) {
                ItemCarro i = optional.get();
                i.setCantidad(i.getCantidad() + 1);
            }
        } else {
            // Si no existe, añade el nuevo ítem a la lista.
            this.items.add(itemCarro);
        }
    }

    /*
     * Devuelve la lista de todos los ítems en el carro.
     *
     * @return una lista de objetos ItemCarro.
     */
    public List<ItemCarro> getItems() {
        return items;
    }

    /*
     * Calcula el total del carro de compras.
     *
     * @return la suma de los subtotales de todos los ítems.
     */
    public double getTotal() {
        // Utiliza un stream para sumar los subtotales de cada ítem en el carro.
        return items.stream().mapToDouble(ItemCarro::getSubtotal).sum();
    }
}
