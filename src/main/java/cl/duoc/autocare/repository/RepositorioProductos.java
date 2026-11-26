package cl.duoc.autocare.repository;

import cl.duoc.autocare.model.Producto;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

/**
 * Acceso a la coleccion "productos" mediante Spring Data MongoDB.
 */
public interface RepositorioProductos extends MongoRepository<Producto, Long> {

    /** Devuelve el producto con el id numerico mas alto (para generar el siguiente). */
    Optional<Producto> findTopByOrderByIdDesc();
}
