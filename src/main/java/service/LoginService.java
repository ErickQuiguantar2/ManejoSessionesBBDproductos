// Erick SANGUÑA, Ain Morales, Jesus Viera
// Fecha: 24/05/2024
package service;

import jakarta.servlet.http.HttpServletRequest;
import java.util.Optional;

/*
 * Interfaz que define el contrato para los servicios de autenticación.
 */
public interface LoginService {

    /*
     * Obtiene el nombre de usuario de la sesión actual.
     *
     * @param request el objeto HttpServletRequest que contiene la sesión.
     * @return un Optional que contiene el nombre de usuario si existe, o un Optional vacío si no.
     */
    Optional<String> getUsername(HttpServletRequest request);
}
