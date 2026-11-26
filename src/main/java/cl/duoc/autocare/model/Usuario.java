package cl.duoc.autocare.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Usuario del sistema. Se guarda en la coleccion "usuarios".
 * La contrasena se guarda encriptada con BCrypt y jamas se devuelve en las respuestas.
 */
@Getter
@Setter
@NoArgsConstructor
@Document(collection = "usuarios")
public class Usuario {

    @Id
    @Schema(description = "Identificador unico del usuario")
    private String id;

    @Schema(description = "RUN del usuario", example = "12.345.678-5")
    private String rut;

    @Schema(description = "Nombre completo", example = "Cliente AutoCare")
    private String nombre;

    private String apellidos;

    @Indexed(unique = true)
    @Schema(description = "Correo unico", example = "cliente@duoc.cl")
    private String correo;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @Schema(description = "Contrasena (se encripta con BCrypt)")
    private String password;

    @Schema(description = "Telefono de contacto", example = "+56912345678")
    private String celular;

    private String telefono;

    private String fechaNacimiento;

    private String region;

    private String comuna;

    private String direccion;

    @Schema(description = "Rol del usuario", example = "CLIENTE")
    private Rol rol;

    @Schema(description = "true si es una cuenta semilla protegida (no editable)")
    private boolean base;
}
