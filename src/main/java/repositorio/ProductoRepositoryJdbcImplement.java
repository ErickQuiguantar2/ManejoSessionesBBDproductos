// Erick SANGUÑA, Ain Morales, Jesus Viera
// Fecha: 24/05/2024
package repositorio;

import models.Categoria;
import models.Producto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/*
 * Implementación del repositorio de productos que utiliza JDBC para la persistencia.
 */
public class ProductoRepositoryJdbcImplement implements Repository<Producto> {

    // Conexión a la base de datos.
    private Connection conn;

    /*
     * Constructor que recibe la conexión a la base de datos.
     *
     * @param conn la conexión a la base de datos.
     */
    public ProductoRepositoryJdbcImplement(Connection conn) {
        this.conn = conn;
    }

    /*
     * Lista todos los productos de la base de datos.
     *
     * @return una lista de productos.
     */
    @Override
    public List<Producto> listar() {
        List<Producto> productos = new ArrayList<>();
        // Consulta SQL para obtener todos los productos con su categoría.
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("select p.*, c.nombreCategoria as categoria from producto as p INNER JOIN categoria as c ON (p.idCategoria = c.id) order by p.id ASC")) {
            // Itera sobre los resultados y los convierte en objetos Producto.
            while (rs.next()) {
                Producto p = getProducto(rs);
                productos.add(p);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return productos;
    }

    /*
     * Busca un producto por su ID.
     *
     * @param id el ID del producto a buscar.
     * @return el producto encontrado, o null si no existe.
     */
    @Override
    public Producto porId(Long id) {
        Producto producto = null;
        // Consulta SQL para buscar un producto por su ID.
        try (PreparedStatement stmt = conn.prepareStatement("select p.*, c.nombreCategoria as categoria from producto as p INNER JOIN categoria as c ON (p.idCategoria = c.id) where p.id=?")) {
            stmt.setLong(1, id);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    producto = getProducto(rs);
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return producto;
    }

    /*
     * Guarda o actualiza un producto en la base de datos.
     *
     * @param producto el producto a guardar.
     */
    @Override
    public void guardar(Producto producto) {
        String sql;
        // Determina si es una operación de inserción o actualización.
        if (producto.getId() != null && producto.getId() > 0) {
            // SQL para actualizar un producto existente.
            sql = "update producto set nombre=?, idCategoria=?, stock=?, precio=?, descripcion=?, " +
                    "fecha_elaboracion=?, fecha_caducidad=?, condicion=? where id=?";
        } else {
            // SQL para insertar un nuevo producto.
            sql = "insert into producto (nombre, idCategoria, stock, precio, descripcion, " +
                    "fecha_elaboracion, fecha_caducidad, condicion) " +
                    "values (?,?,?,?,?,?,?,?)";
        }

        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            // Asigna los valores del producto a la consulta preparada.
            stmt.setString(1, producto.getNombre());
            stmt.setLong(2, producto.getCategoria().getId());
            stmt.setInt(3, producto.getStock());
            stmt.setDouble(4, producto.getPrecio());
            stmt.setString(5, producto.getDescripcion());
            stmt.setDate(6, Date.valueOf(producto.getFechaElaboracion()));
            stmt.setDate(7, Date.valueOf(producto.getFechaCaducidad()));
            stmt.setInt(8, producto.getCondicion());

            if (producto.getId() != null && producto.getId() > 0) {
                stmt.setLong(9, producto.getId());
            }
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /*
     * Elimina un producto de la base de datos por su ID.
     *
     * @param id el ID del producto a eliminar.
     */
    @Override
    public void eliminar(Long id) {
        try (PreparedStatement stmt = conn.prepareStatement("delete from producto where id=?")) {
            stmt.setLong(1, id);
            stmt.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    /*
     * Metodo auxiliar para crear un objeto Producto a partir de un ResultSet.
     *
     * @param rs el ResultSet con los datos del producto.
     * @return un objeto Producto.
     * @throws SQLException si ocurre un error al acceder a los datos del ResultSet.
     */
    private static Producto getProducto(ResultSet rs) throws SQLException {
        Producto p = new Producto();
        p.setId(rs.getLong("id"));
        p.setNombre(rs.getString("nombre"));
        p.setStock(rs.getInt("stock"));
        p.setPrecio(rs.getDouble("precio"));
        p.setDescripcion(rs.getString("descripcion"));
        p.setFechaElaboracion(rs.getDate("fecha_elaboracion").toLocalDate());
        p.setFechaCaducidad(rs.getDate("fecha_caducidad").toLocalDate());
        p.setCondicion(rs.getInt("condicion"));

        Categoria c = new Categoria();
        c.setId(rs.getLong("idCategoria"));
        c.setNombre(rs.getString("categoria"));
        p.setCategoria(c);

        return p;
    }
}
