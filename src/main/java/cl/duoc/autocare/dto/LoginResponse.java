package cl.duoc.autocare.dto;

/**
 * Respuesta del inicio de sesion: token JWT y datos basicos del usuario.
 */
public record LoginResponse(
        String token,
        String nombre,
        String correo,
        String rol) {
}
