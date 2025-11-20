// Erick SANGUÑA, Ain Morales, Jesus Viera
// Fecha: 24/05/2024
package repositorio;

import java.sql.SQLException;
import java.util.List;

/*
 * Interfaz genérica para repositorios que define las operaciones CRUD básicas.
 *
 * @param <T> el tipo de la entidad con la que trabaja el repositorio.
 */
public interface Repository<T> {

    /*
     * Devuelve una lista de todas las entidades.
     *
     * @return una lista de entidades.
     * @throws SQLException si ocurre un error de acceso a la base de datos.
     */
    List<T> listar() throws SQLException;

    /*
     * Busca una entidad por su identificador único.
     *
     * @param id el ID de la entidad a buscar.
     * @return la entidad encontrada, o null si no se encuentra.
     * @throws SQLException si ocurre un error de acceso a la base de datos.
     */
    T porId(Long id) throws SQLException;

    /*
     * Guarda o actualiza una entidad en la base de datos.
     *
     * @param t la entidad a guardar.
     * @throws SQLException si ocurre un error de acceso a la base de datos.
     */
    void guardar(T t) throws SQLException;

    /*
     * Elimina una entidad de la base de datos por su ID.
     *
     * @param id el ID de la entidad a eliminar.
     * @throws SQLException si ocurre un error de acceso a la base de datos.
     */
    void eliminar(Long id) throws SQLException;
}
