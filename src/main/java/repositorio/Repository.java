package repositorio;

import java.util.List;

public interface Repository<T> {
    // Implementamos un metodo para listar
    List<T> listar();
    T porId(Long id);
    void guardar(T t);
    void eliminar(Long id);
}
