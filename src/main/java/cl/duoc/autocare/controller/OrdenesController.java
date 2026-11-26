package cl.duoc.autocare.controller;

import cl.duoc.autocare.dto.EstadoRequest;
import cl.duoc.autocare.model.Orden;
import cl.duoc.autocare.service.OrdenesService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

/**
 * Endpoints de ordenes de compra.
 * - Crear: cualquier usuario autenticado (cliente, vendedor o administrador).
 * - Ver/actualizar estado: administrador y vendedor.
 * - Eliminar: administrador.
 */
@RestController
@RequestMapping("/api/v1/ordenes")
@Tag(name = "Ordenes", description = "Ordenes de compra")
@SecurityRequirement(name = "bearerAuth")
public class OrdenesController {

    private final OrdenesService servicio;

    public OrdenesController(OrdenesService servicio) {
        this.servicio = servicio;
    }

    @Operation(summary = "Listar ordenes")
    @GetMapping
    public List<Orden> listar() {
        return servicio.listar();
    }

    @Operation(summary = "Detalle de una orden")
    @GetMapping("/{id}")
    public Orden obtener(@PathVariable String id) {
        return servicio.obtener(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Orden no encontrada"));
    }

    @Operation(summary = "Crear orden (checkout)")
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Orden crear(@RequestBody Orden orden) {
        return servicio.crear(orden);
    }

    @Operation(summary = "Cambiar el estado de una orden")
    @PutMapping("/{id}/estado")
    public Orden actualizarEstado(@PathVariable String id, @RequestBody EstadoRequest request) {
        return servicio.actualizarEstado(id, request.estado());
    }

    @Operation(summary = "Eliminar una orden")
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminar(@PathVariable String id) {
        servicio.eliminar(id);
    }
}
