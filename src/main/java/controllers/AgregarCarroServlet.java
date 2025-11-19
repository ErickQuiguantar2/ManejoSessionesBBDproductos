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

@WebServlet("/agregar-carro")
public class AgregarCarroServlet extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

        // 1. Obtener el ID del producto
        Long id = Long.parseLong(req.getParameter("id"));

        // 2. Traemos la conexión de la solicitud (inyectada por el ConexionFilter)
        Connection conn = (Connection) req.getAttribute("conn");

        // 3. Instanciamos el servicio con la conexión
        ProductoService service = new ProductoServiceImplement(conn);
        Optional<Producto> producto = service.porId(id);

        if (producto.isPresent()) {

            // 4. Creamos el ítem del carrito
            ItemCarro item = new ItemCarro(1, producto.get());
            HttpSession session = req.getSession();

            // 5. Obtenemos o creamos el carrito (DetalleCarro) en la sesión
            DetalleCarro detalleCarro;
            if (session.getAttribute("carro") == null) {
                detalleCarro = new DetalleCarro();
                session.setAttribute("carro", detalleCarro);
            } else {
                detalleCarro = (DetalleCarro) session.getAttribute("carro");
            }

            // 6. Añadimos el ítem
            detalleCarro.addItemCarro(item);
        }

        // 7. Redirigimos a la vista del carrito
        resp.sendRedirect(req.getContextPath() + "/ver-carro");
    }
}
