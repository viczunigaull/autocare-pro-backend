package cl.duoc.autocare.model;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Producto del catalogo. Se guarda en la coleccion "productos" de MongoDB.
 */
@Getter
@Setter
@NoArgsConstructor
@Document(collection = "productos")
public class Producto {

    @Id
    @Schema(description = "Identificador unico del producto", example = "1")
    private Long id;

    @Schema(description = "Codigo SKU", example = "PRD001")
    private String codigo;

    @Schema(description = "Nombre del producto", example = "Aceite de Motor 5W-30 4L")
    private String nombre;

    @Schema(description = "Descripcion del producto")
    private String descripcion;

    @Schema(description = "Categoria (aceites, detailing, electricidad, accesorios, motor, frenos, carroceria)", example = "aceites")
    private String categoria;

    @Schema(description = "Precio en pesos chilenos", example = "34990")
    private int precio;

    @Schema(description = "Unidades disponibles", example = "25")
    private int stock;

    @Schema(description = "Umbral de stock critico (opcional)")
    private Integer stockCritico;

    @Schema(description = "Ruta o URL de la imagen")
    private String imagen;
}
