package cl.duoc.autocare.service;

import cl.duoc.autocare.model.Usuario;
import cl.duoc.autocare.repository.RepositorioUsuarios;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Logica de negocio de usuarios (administracion).
 */
@Service
public class UsuariosService {

    private final RepositorioUsuarios repositorio;
    private final PasswordEncoder passwordEncoder;

    public UsuariosService(RepositorioUsuarios repositorio, PasswordEncoder passwordEncoder) {
        this.repositorio = repositorio;
        this.passwordEncoder = passwordEncoder;
    }

    public List<Usuario> listar() {
        return repositorio.findAll(Sort.by(Sort.Direction.ASC, "nombre"));
    }

    public Optional<Usuario> obtener(String id) {
        return repositorio.findById(id);
    }

    public Usuario crear(Usuario usuario) {
        if (usuario.getCorreo() == null || usuario.getCorreo().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El correo es obligatorio");
        }
        if (repositorio.existsByCorreoIgnoreCase(usuario.getCorreo())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "El correo ya esta registrado");
        }
        if (usuario.getId() == null || usuario.getId().isBlank()) {
            usuario.setId(UUID.randomUUID().toString());
        }
        if (usuario.getPassword() != null && !usuario.getPassword().isBlank()) {
            usuario.setPassword(passwordEncoder.encode(usuario.getPassword()));
        }
        return repositorio.save(usuario);
    }

    public Usuario actualizar(String id, Usuario datos) {
        Usuario existente = repositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));

        if (datos.getRut() != null) existente.setRut(datos.getRut());
        if (datos.getNombre() != null) existente.setNombre(datos.getNombre());
        if (datos.getCorreo() != null) existente.setCorreo(datos.getCorreo());
        if (datos.getCelular() != null) existente.setCelular(datos.getCelular());
        if (datos.getRol() != null) existente.setRol(datos.getRol());
        if (datos.getPassword() != null && !datos.getPassword().isBlank()) {
            existente.setPassword(passwordEncoder.encode(datos.getPassword()));
        }

        return repositorio.save(existente);
    }

    public void eliminar(String id) {
        if (!repositorio.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado");
        }
        repositorio.deleteById(id);
    }
}
