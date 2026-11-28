package cl.duoc.autocare.service;

import cl.duoc.autocare.model.ItemOrden;
import cl.duoc.autocare.model.Orden;
import cl.duoc.autocare.repository.RepositorioOrdenes;
import cl.duoc.autocare.repository.RepositorioProductos;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

/**
 * Logica de negocio de las ordenes de compra.
 */
@Service
public class OrdenesService {

    private final RepositorioOrdenes repositorio;
    private final RepositorioProductos repositorioProductos;

    public OrdenesService(RepositorioOrdenes repositorio, RepositorioProductos repositorioProductos) {
        this.repositorio = repositorio;
        this.repositorioProductos = repositorioProductos;
    }

    public List<Orden> listar() {
        return repositorio.findAll(Sort.by(Sort.Direction.DESC, "fecha"));
    }

    public Optional<Orden> obtener(String id) {
        return repositorio.findById(id);
    }

    public Orden crear(Orden orden) {
        if (orden.getItems() == null || orden.getItems().isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La orden no tiene productos");
        }
        orden.setId("OC-" + System.currentTimeMillis());
        if (orden.getFecha() == null || orden.getFecha().isBlank()) {
            orden.setFecha(Instant.now().toString());
        }
        if (orden.getEstado() == null || orden.getEstado().isBlank()) {
            orden.setEstado("Pendiente");
        }
        Orden guardada = repositorio.save(orden);
        descontarStock(guardada);
        return guardada;
    }

    /** Resta del stock de cada producto la cantidad comprada en la orden. */
    private void descontarStock(Orden orden) {
        for (ItemOrden item : orden.getItems()) {
            if (item.getId() == null) {
                continue;
            }
            repositorioProductos.findById(item.getId()).ifPresent(producto -> {
                int nuevoStock = Math.max(0, producto.getStock() - item.getCantidad());
                producto.setStock(nuevoStock);
                repositorioProductos.save(producto);
            });
        }
    }

    public Orden actualizarEstado(String id, String estado) {
        if (estado == null || estado.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El estado es obligatorio");
        }
        Orden existente = repositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Orden no encontrada"));
        existente.setEstado(estado);
        return repositorio.save(existente);
    }

    public void eliminar(String id) {
        if (!repositorio.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Orden no encontrada");
        }
        repositorio.deleteById(id);
    }
}
