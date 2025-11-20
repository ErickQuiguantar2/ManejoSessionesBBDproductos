// Erick SANGUÑA, Ain Morales, Jesus Viera
// Fecha: 24/05/2024
package service;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import java.util.Optional;

/*
 * Implementación del servicio de autenticación que utiliza la sesión HTTP.
 */
public class LoginServiceSessionImpl implements LoginService {

    /*
     * Obtiene el nombre de usuario almacenado en la sesión HTTP.
     *
     * @param request el objeto HttpServletRequest que contiene la sesión.
     * @return un Optional que contiene el nombre de usuario si está en la sesión, o un Optional vacío si no.
     */
    @Override
    public Optional<String> getUsername(HttpServletRequest request) {
        // Obtiene la sesión actual, sin crear una nueva si no existe.
        HttpSession session = request.getSession();
        // Obtiene el atributo "username" de la sesión.
        String username = (String) session.getAttribute("username");
        // Si el nombre de usuario no es nulo, lo envuelve en un Optional.
        if (username != null) {
            return Optional.of(username);
        }
        // Si es nulo, devuelve un Optional vacío.
        return Optional.empty();
    }
}
