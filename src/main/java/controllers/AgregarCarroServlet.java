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

        Long id = Long.parseLong(req.getParameter("id"));
        ProductoService service = new ProductoServiceImplement();
        Optional<Producto> producto = service.porId(id);

        if (producto.isPresent()) {

            ItemCarro item = new ItemCarro(1, producto.get());

            HttpSession session = req.getSession();
            DetalleCarro detalleCarro;

            if (session.getAttribute("carro") == null) {
                detalleCarro = new DetalleCarro();
                session.setAttribute("carro", detalleCarro);
            } else {
                detalleCarro = (DetalleCarro) session.getAttribute("carro");
            }

            detalleCarro.addItemCarro(item);
        }

        resp.sendRedirect(req.getContextPath() + "/ver-carro");
    }
}
