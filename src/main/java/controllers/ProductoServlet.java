// Erick SANGUÑA, Ain Morales, Jesus Viera
// Fecha: 24/05/2024
package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import models.Producto;
import service.LoginService;
import service.LoginServiceSessionImpl;
import service.ProductoService;
import service.ProductoServiceImplement;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.util.List;
import java.util.Optional;

/*
 * Servlet que muestra el listado de productos.
 */
@WebServlet({"/productos.html", "/productos"})
public class ProductoServlet extends HttpServlet {

    /*
     * Maneja las peticiones GET para mostrar la lista de productos.
     *
     * @param req  el objeto HttpServletRequest.
     * @param resp el objeto HttpServletResponse.
     * @throws ServletException si ocurre un error en el servlet.
     * @throws IOException      si ocurre un error de entrada/salida.
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // Crea una instancia del servicio de productos para obtener la lista.
        ProductoService service = new ProductoServiceImplement();
        List<Producto> productos = service.listar();

        // Comprueba si hay un usuario autenticado.
        LoginService auth = new LoginServiceSessionImpl();
        Optional<String> usernameOptional = auth.getUsername(req);

        resp.setContentType("text/html;charset=UTF-8");

        try (PrintWriter out = resp.getWriter()) {

            out.println("<!DOCTYPE html>");
            out.println("<html><head><meta charset='UTF-8'><title>Listado de Productos</title></head><body>");
            out.println("<h1>Listado de Productos</h1>");

            // Si hay un usuario, muestra un mensaje de bienvenida.
            if (usernameOptional.isPresent()) {
                out.println("<div style='color: blue;'>Hola " + usernameOptional.get() + " Bienvenido!</div>");
            }

            out.println("<table>");
            out.println("<tr><th>id</th><th>nombre</th><th>tipo</th>");

            // Si el usuario está autenticado, muestra también el precio y la opción de agregar al carro.
            if (usernameOptional.isPresent()) {
                out.println("<th>precio</th><th>Opciones</th>");
            }

            out.println("</tr>");

            // Itera sobre la lista de productos y los muestra en una tabla.
            productos.forEach(p -> {
                out.println("<tr>");
                out.println("<td>" + p.getId() + "</td>");
                out.println("<td>" + p.getNombre() + "</td>");
                out.println("<td>" + p.getCategoria().getNombre() + "</td>");

                if (usernameOptional.isPresent()) {
                    out.println("<td>" + p.getPrecio() + "</td>");
                    // Enlace para agregar el producto al carro de compras.
                    out.println("<td><a href='"
                            + req.getContextPath()
                            + "/agregar-carro?id="
                            + p.getId()
                            + "'>Agregar Producto al carro</a></td>");
                }
                out.println("</tr>");
            });

            out.println("</table></body></html>");
        }
    }
}
