// Erick SANGUÑA, Ain Morales, Jesus Viera
// Fecha: 24/05/2024
package service;

/**
 * Excepción personalizada para errores específicos de JDBC en la capa de servicio.
 * Extiende de RuntimeException para no forzar su captura.
 */
public class ServiceJdbcException extends RuntimeException {

    /**
     * Constructor que recibe un mensaje de error.
     *
     * @param message el mensaje que describe la excepción.
     */
    public ServiceJdbcException(String message) {
        super(message);
    }

    /**
     * Constructor que recibe un mensaje de error y la causa original.
     *
     * @param message el mensaje que describe la excepción.
     * @param cause   la causa original de la excepción.
     */
    public ServiceJdbcException(String message, Throwable cause) {
        super(message, cause);
    }
}
