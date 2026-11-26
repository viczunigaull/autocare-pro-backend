package cl.duoc.autocare.dto;

/**
 * Cuerpo de la peticion de registro (siempre crea un rol CLIENTE).
 */
public record RegisterRequest(
        String nombre,
        String correo,
        String password,
        String rut,
        String celular) {
}
