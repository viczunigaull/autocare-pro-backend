package cl.duoc.autocare.service;

import cl.duoc.autocare.model.Producto;
import cl.duoc.autocare.repository.RepositorioProductos;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

/**
 * Logica de negocio del catalogo de productos.
 */
@Service
public class ProductosService {

    private final RepositorioProductos repositorio;

    public ProductosService(RepositorioProductos repositorio) {
        this.repositorio = repositorio;
    }

    public List<Producto> listar() {
        return repositorio.findAll(Sort.by(Sort.Direction.ASC, "id"));
    }

    public Optional<Producto> obtener(Long id) {
        return repositorio.findById(id);
    }

    public Producto crear(Producto producto) {
        if (producto.getNombre() == null || producto.getNombre().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El nombre es obligatorio");
        }
        if (producto.getId() == null) {
            producto.setId(siguienteId());
        }
        return repositorio.save(producto);
    }

    public Producto actualizar(Long id, Producto datos) {
        Producto existente = repositorio.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));

        existente.setCodigo(datos.getCodigo());
        existente.setNombre(datos.getNombre());
        existente.setDescripcion(datos.getDescripcion());
        existente.setCategoria(datos.getCategoria());
        existente.setPrecio(datos.getPrecio());
        existente.setStock(datos.getStock());
        existente.setStockCritico(datos.getStockCritico());
        existente.setImagen(datos.getImagen());

        return repositorio.save(existente);
    }

    public void eliminar(Long id) {
        if (!repositorio.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado");
        }
        repositorio.deleteById(id);
    }

    /** Genera el siguiente id numerico (max + 1). */
    private Long siguienteId() {
        return repositorio.findTopByOrderByIdDesc()
                .map(p -> p.getId() + 1)
                .orElse(1L);
    }
}
