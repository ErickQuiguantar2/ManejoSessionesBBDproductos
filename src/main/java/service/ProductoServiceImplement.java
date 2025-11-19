package service;

import models.Producto;
import repositorio.ProductoRepositoryJdbcImplement;
import repositorio.Repository;

import java.sql.Connection;
import java.util.List;
import java.util.Optional;

public class ProductoServiceImplement implements ProductoService {
    private Repository<Producto> repositoryJdbc;

    public ProductoServiceImplement(Connection connection) {
        this.repositoryJdbc = new ProductoRepositoryJdbcImplement(connection);
    }

    @Override
    public List<Producto> listar() {
        return repositoryJdbc.listar();
    }

    @Override
    public Optional<Producto> porId(Long id) {
        return Optional.ofNullable(repositoryJdbc.porId(id));
    }
}
