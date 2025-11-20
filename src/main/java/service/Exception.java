// Erick SANGUÑA, Ain Morales, Jesus Viera
// Fecha: 24/05/2024
package service;

/*
 * Excepción personalizada para la capa de servicio.
 * Extiende de RuntimeException para no forzar su captura.
 */
public class Exception extends RuntimeException {

    /*
     * Constructor que recibe un mensaje de error.
     *
     * @param mensaje el mensaje que describe la excepción.
     */
    public Exception(String mensaje) {
        super(mensaje);
    }

    /*
     * Constructor que recibe un mensaje de error y la causa original.
     *
     * @param mensaje el mensaje que describe la excepción.
     * @param cause   la causa original de la excepción.
     */
    public Exception(String mensaje, Throwable cause) {
        super(mensaje, cause);
    }
}
