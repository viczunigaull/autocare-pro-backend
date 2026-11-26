package cl.duoc.autocare.controller;

import cl.duoc.autocare.dto.LoginRequest;
import cl.duoc.autocare.dto.LoginResponse;
import cl.duoc.autocare.dto.RegisterRequest;
import cl.duoc.autocare.model.Usuario;
import cl.duoc.autocare.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

/**
 * Endpoints de autenticacion.
 */
@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Auth", description = "Autenticacion y registro de usuarios")
public class AuthController {

    private final AuthService servicio;

    public AuthController(AuthService servicio) {
        this.servicio = servicio;
    }

    @Operation(summary = "Iniciar sesion", description = "Valida credenciales y devuelve un token JWT con el rol.")
    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request) {
        return servicio.login(request.correo(), request.password());
    }

    @Operation(summary = "Registrar cliente", description = "Crea un usuario con rol CLIENTE.")
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public Usuario registrar(@RequestBody RegisterRequest request) {
        return servicio.registrar(request);
    }
}
