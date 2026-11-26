package cl.duoc.autocare.service;

import cl.duoc.autocare.dto.LoginResponse;
import cl.duoc.autocare.dto.RegisterRequest;
import cl.duoc.autocare.model.Rol;
import cl.duoc.autocare.model.Usuario;
import cl.duoc.autocare.repository.RepositorioUsuarios;
import cl.duoc.autocare.security.JwtUtil;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

/**
 * Logica de negocio de autenticacion: login y registro.
 */
@Service
public class AuthService {

    private final RepositorioUsuarios repositorio;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(RepositorioUsuarios repositorio, PasswordEncoder passwordEncoder, JwtUtil jwtUtil) {
        this.repositorio = repositorio;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public LoginResponse login(String correo, String password) {
        if (correo == null || correo.isBlank() || password == null || password.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Correo y contrasena son obligatorios");
        }

        Usuario usuario = repositorio.findByCorreoIgnoreCase(correo)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales incorrectas"));

        if (!passwordEncoder.matches(password, usuario.getPassword())) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales incorrectas");
        }

        String token = jwtUtil.generarToken(usuario.getCorreo(), usuario.getRol().name());
        return new LoginResponse(token, usuario.getNombre(), usuario.getCorreo(), usuario.getRol().name());
    }

    public Usuario registrar(RegisterRequest request) {
        if (request.nombre() == null || request.nombre().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre es obligatorio");
        }
        if (request.correo() == null || request.correo().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El correo es obligatorio");
        }
        if (request.password() == null || request.password().length() < 4) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La contrasena debe tener al menos 4 caracteres");
        }
        if (repositorio.existsByCorreoIgnoreCase(request.correo())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El correo ya esta registrado");
        }

        Usuario usuario = new Usuario();
        usuario.setId(UUID.randomUUID().toString());
        usuario.setNombre(request.nombre().trim());
        usuario.setCorreo(request.correo().trim());
        usuario.setPassword(passwordEncoder.encode(request.password()));
        usuario.setRut(request.rut());
        usuario.setCelular(request.celular());
        usuario.setRol(Rol.CLIENTE);

        return repositorio.save(usuario);
    }
}
