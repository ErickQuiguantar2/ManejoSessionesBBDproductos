package Filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletResponse;
import service.ServiceJdbcException;
import util.Conexion;

import java.io.IOException;
import java.sql.Connection;
import java.sql.SQLException;

@WebFilter("/*")
public class ConexionFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

        // Llamamos a la conexión
        try (Connection connection = Conexion.getConnection()) {

            // Verificamos que la conexión no se realice automáticamente
            if (connection.getAutoCommit()) {
                // cambiamos a una conexión manual
                connection.setAutoCommit(false);
            }

            try {
                request.setAttribute("conn", connection);
                chain.doFilter(request, response);
                connection.commit(); // Confirmamos la transacción

            } catch (SQLException | ServiceJdbcException e) {

                connection.rollback(); // Deshacemos la transacción en caso de error

                ((HttpServletResponse)response).sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, e.getMessage());
                e.printStackTrace();

            }

        } catch (SQLException throwables) {
            throwables.printStackTrace();
            throw new RuntimeException(throwables);
        }
    }
}
