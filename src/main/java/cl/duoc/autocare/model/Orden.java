package cl.duoc.autocare.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

/**
 * Orden de compra. Se guarda en la coleccion "ordenes".
 */
@Getter
@Setter
@NoArgsConstructor
@Document(collection = "ordenes")
public class Orden {

    @Id
    @Schema(description = "Folio de la orden (OC-...)", example = "OC-1732500000000")
    private String id;

    @Schema(description = "Fecha de creacion en formato ISO-8601")
    private String fecha;

    @Schema(description = "Nombre del cliente")
    private String cliente;

    private String correo;
    private String rut;
    private String telefono;
    private String direccion;

    @Schema(description = "Productos comprados")
    private List<ItemOrden> items = new ArrayList<>();

    private int subtotal;

    @Schema(description = "Codigo de cupon aplicado (opcional)")
    private String cupon;

    private int descuento;

    private int total;

    @Schema(description = "Estado de la orden (Pendiente, Pagada, ...)", example = "Pendiente")
    private String estado;

    @Schema(description = "Origen de la venta: cliente o vendedor", example = "cliente")
    private String origen;

    @Schema(description = "Vendedor que registro la venta (si aplica)")
    private String vendedor;
}
