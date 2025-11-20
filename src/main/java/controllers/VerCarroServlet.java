// Erick SANGUÑA, Ain Morales, Jesus Viera
// Fecha: 24/05/2024
package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

/**
 * Servlet que muestra el contenido del carro de compras.
 */
@WebServlet("/ver-carro")
public class VerCarroServlet extends HttpServlet {

    /**
     * Maneja las peticiones GET para mostrar el carro de compras.
     * Simplemente reenvía la petición a la página JSP que renderiza el carro.
     *
     * @param req  el objeto HttpServletRequest.
     * @param resp el objeto HttpServletResponse.
     * @throws ServletException si ocurre un error en el servlet.
     * @throws IOException      si ocurre un error de entrada/salida.
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Reenvía la petición al archivo carro.jsp para que sea renderizado.
        getServletContext().getRequestDispatcher("/carro.jsp").forward(req, resp);
    }
}
