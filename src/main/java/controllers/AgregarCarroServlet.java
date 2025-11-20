// Erick SANGUÑA, Ain Morales, Jesus Viera
// Fecha: 24/05/2024
package controllers;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.sql.Connection;
import java.util.Optional;

import models.DetalleCarro;
import models.ItemCarro;
import models.Producto;
import service.ProductoService;
import service.ProductoServiceImplement;

/*
 * Servlet que gestiona la adición de productos al carro de compras.
 */
@WebServlet("/agregar-carro")
public class AgregarCarroServlet extends HttpServlet {

    /*
     * Maneja las peticiones GET para agregar un producto al carro.
     *
     * @param req  el objeto HttpServletRequest.
     * @param resp el objeto HttpServletResponse.
     * @throws ServletException si ocurre un error en el servlet.
     * @throws IOException      si ocurre un error de entrada/salida.
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // Obtiene el ID del producto desde los parámetros de la petición.
        Long id = Long.parseLong(req.getParameter("id"));
        // Utiliza el servicio de productos para buscar el producto por su ID.
        ProductoService service = new ProductoServiceImplement();
        Optional<Producto> producto = service.porId(id);

        // Si el producto existe, lo añade al carro.
        if (producto.isPresent()) {
            // Crea un nuevo ítem de carro con cantidad 1.
            ItemCarro item = new ItemCarro(1, producto.get());

            // Obtiene la sesión actual.
            HttpSession session = req.getSession();
            DetalleCarro detalleCarro;

            // Comprueba si ya existe un carro en la sesión.
            if (session.getAttribute("carro") == null) {
                // Si no existe, crea un nuevo carro y lo guarda en la sesión.
                detalleCarro = new DetalleCarro();
                session.setAttribute("carro", detalleCarro);
            } else {
                // Si ya existe, lo recupera de la sesión.
                detalleCarro = (DetalleCarro) session.getAttribute("carro");
            }

            // Añade el nuevo ítem al carro.
            detalleCarro.addItemCarro(item);
        }

        // Redirige al usuario a la página para ver el contenido del carro.
        resp.sendRedirect(req.getContextPath() + "/ver-carro");
    }
}
