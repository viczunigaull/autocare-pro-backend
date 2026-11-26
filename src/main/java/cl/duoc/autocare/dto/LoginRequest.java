package cl.duoc.autocare.dto;

/**
 * Cuerpo de la peticion de inicio de sesion.
 */
public record LoginRequest(String correo, String password) {
}
