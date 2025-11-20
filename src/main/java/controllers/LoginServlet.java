// Erick SANGUÑA, Ain Morales, Jesus Viera
// Fecha: 24/05/2024
package controllers;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import service.LoginService;
import service.LoginServiceSessionImpl;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.Optional;

/*
 * Servlet que gestiona el inicio de sesión de los usuarios.
 */
@WebServlet({"/login", "/login.html"})
public class LoginServlet extends HttpServlet {

    // Credenciales de usuario hardcodeadas para la autenticación.
    final static String USERNAME = "admin";
    final static String PASSWORD = "12345";

    /*
     * Maneja las peticiones GET. Muestra la página de bienvenida si el usuario ya ha iniciado sesión,
     * o redirige al formulario de login si no.
     *
     * @param req  el objeto HttpServletRequest.
     * @param resp el objeto HttpServletResponse.
     * @throws ServletException si ocurre un error en el servlet.
     * @throws IOException      si ocurre un error de entrada/salida.
     */
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Utiliza el servicio de autenticación para comprobar si el usuario ya ha iniciado sesión.
        LoginService auth = new LoginServiceSessionImpl();
        Optional<String> usernameOptional = auth.getUsername(req);

        // Si el usuario ya está autenticado, muestra un mensaje de bienvenida.
        if (usernameOptional.isPresent()) {
            resp.setContentType("text/html;charset=UTF-8");
            try (PrintWriter out = resp.getWriter()) {
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("<head><meta charset='UTF-8'><title>Hola " + usernameOptional.get() + "</title></head>");
                out.println("<body>");
                out.println("<h1>Hola " + usernameOptional.get() + " has iniciado sesión con éxito!</h1>");
                out.println("<p><a href='" + req.getContextPath() + "/index.html'>volver</a></p>");
                out.println("<p><a href='" + req.getContextPath() + "/logout'>cerrar sesión</a></p>");
                out.println("</body></html>");
            }
        } else {
            // Si no está autenticado, reenvía la petición al formulario de login.
            getServletContext().getRequestDispatcher("/login.jsp").forward(req, resp);
        }
    }

    /*
     * Maneja las peticiones POST. Procesa los datos del formulario de login.
     *
     * @param req  el objeto HttpServletRequest.
     * @param resp el objeto HttpServletResponse.
     * @throws ServletException si ocurre un error en el servlet.
     * @throws IOException      si ocurre un error de entrada/salida.
     */
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        // Obtiene el usuario y la contraseña del formulario.
        String username = req.getParameter("username");
        String password = req.getParameter("password");

        // Comprueba si las credenciales son correctas.
        if (USERNAME.equals(username) && PASSWORD.equals(password)) {
            // Si son correctas, crea una sesión y guarda el nombre de usuario.
            HttpSession session = req.getSession();
            session.setAttribute("username", username);
            // Redirige a la página de bienvenida.
            resp.sendRedirect(req.getContextPath() + "/login.html");
        } else {
            // Si las credenciales son incorrectas, envía un error de no autorizado.
            resp.sendError(HttpServletResponse.SC_UNAUTHORIZED,
                    "Lo sentimos no esta autorizado para ingresar a esta página!");
        }
    }
}
