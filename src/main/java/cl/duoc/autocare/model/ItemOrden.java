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

    private String nombre;
    private int precio;
    private int cantidad;
}
