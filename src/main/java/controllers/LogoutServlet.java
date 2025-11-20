// Erick SANGUÑA, Ain Morales, Jesus Viera
// Fecha: 24/05/2024
package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import service.LoginService;
import service.LoginServiceSessionImpl;

import java.io.IOException;
import java.util.Optional;

/**
 * Servlet que gestiona el cierre de sesión de los usuarios.
 */
@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    /**
     * Maneja las peticiones GET para cerrar la sesión del usuario.
     *
     * @param req  el objeto HttpServletRequest.
     * @param resp el objeto HttpServletResponse.
     * @throws ServletException si ocurre un error en el servlet.
     * @throws IOException      si ocurre un error de entrada/salida.
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Utiliza el servicio de autenticación para comprobar si hay un usuario en la sesión.
        LoginService auth = new LoginServiceSessionImpl();
        Optional<String> usernameOptional = auth.getUsername(req);

        // Si hay un usuario en la sesión, la invalida.
        if (usernameOptional.isPresent()) {
            HttpSession session = req.getSession();
            session.invalidate(); // Cierra la sesión.
        }

        // Redirige al usuario a la página de login.
        resp.sendRedirect(req.getContextPath() + "/login.html");
    }
}
