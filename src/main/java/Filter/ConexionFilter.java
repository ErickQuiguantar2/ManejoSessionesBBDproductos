// Erick SANGUÑA, Ain Morales, Jesus Viera
// Fecha: 24/05/2024
package Filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletResponse;
import util.Conexion;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

/*
 * Filtro que intercepta todas las peticiones para gestionar la conexión a la base de datos.
 * Se asegura de que cada petición tenga una conexión y gestiona las transacciones.
 */
@WebFilter("/*")
public class ConexionFilter implements Filter {

    /*
     * Metodo que se ejecuta por cada petición que coincide con el patrón del filtro.
     *
     * @param request  el objeto ServletRequest que contiene la petición del cliente.
     * @param response el objeto ServletResponse que contiene la respuesta del servlet.
     * @param filterChain el objeto FilterChain para invocar el siguiente filtro o recurso en la cadena.
     * @throws IOException si ocurre un error de entrada/salida.
     * @throws ServletException si ocurre un error en el servlet.
     */
    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain filterChain)
            throws IOException, ServletException {

        // Intenta obtener una conexión a la base de datos utilizando un bloque try-with-resources para asegurar que se cierre.
        try (Connection conn = Conexion.getConnection()) {

            // Si la conexión está en modo auto-commit, lo deshabilita para gestionar las transacciones manualmente.
            if (conn.getAutoCommit()) {
                conn.setAutoCommit(false);
            }

            try {
                // Pone la conexión en el objeto request para que esté disponible en los servlets.
                request.setAttribute("conn", conn);
                // Pasa la petición al siguiente filtro o servlet en la cadena.
                filterChain.doFilter(request, response);
                // S
                conn.commit();

            } catch (SQLException e) {
                // Si ocurre un error de SQL, revierte los cambios de la transacción.
                conn.rollback();
                // Envía una respuesta de error 500 (Internal Server Error) al cliente.
                ((HttpServletResponse) response)
                        .sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e.getMessage());
                // Lanza una ServletException para que el contenedor de servlets maneje el error.
                throw new ServletException(e);
            }

        } catch (SQLException e) {
            // Si no se puede obtener una conexión, lanza una excepción en tiempo de ejecución.
            throw new RuntimeException(e);
        }
    }
}
