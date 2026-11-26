package cl.duoc.autocare.repository;

import cl.duoc.autocare.model.Orden;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * Acceso a la coleccion "ordenes".
 */
public interface RepositorioOrdenes extends MongoRepository<Orden, String> {
}
