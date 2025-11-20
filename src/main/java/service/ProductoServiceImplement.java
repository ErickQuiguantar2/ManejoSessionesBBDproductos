package service;

import models.Producto;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ProductoServiceImplement implements ProductoService {

    @Override
    public List<Producto> listar() {
        return Arrays.asList(
                new Producto(1L, 1, LocalDate.now(), LocalDate.now(), "Notebook gama alta", 10, 175000, "notebook", "computacion"),
                new Producto(2L, 1, LocalDate.now(), LocalDate.now(), "Mesa escritorio", 20, 100000, "mesa escritorio", "oficina"),
                new Producto(3L, 1, LocalDate.now(), LocalDate.now(), "Teclado mecánico", 15, 40000, "teclado mecanico", "computacion")
        );
    }

    @Override
    public Optional<Producto> porId(Long id) {
        return listar().stream().filter(p -> p.getId().equals(id)).findAny();
    }
}
