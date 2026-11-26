package cl.duoc.autocare.repository;

import cl.duoc.autocare.model.Usuario;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

/**
 * Acceso a la coleccion "usuarios".
 */
public interface RepositorioUsuarios extends MongoRepository<Usuario, String> {

    Optional<Usuario> findByCorreoIgnoreCase(String correo);

    boolean existsByCorreoIgnoreCase(String correo);
}
