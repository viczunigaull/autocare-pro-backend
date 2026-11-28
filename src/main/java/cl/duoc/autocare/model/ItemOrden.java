package cl.duoc.autocare.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Linea de una orden: un producto con su cantidad. Se guarda embebida dentro de Orden.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class ItemOrden {

    /** Identificador del producto (se usa para descontar stock al crear la orden). */
    private Long id;

    private String nombre;
    private int precio;
    private int cantidad;
}
