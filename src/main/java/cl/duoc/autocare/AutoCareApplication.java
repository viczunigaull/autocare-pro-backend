package cl.duoc.autocare;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@OpenAPIDefinition(info = @Info(
        title = "AutoCare Pro API",
        description = "Backend de la tienda de repuestos y taller mecanico AutoCare Pro (DSY1104 - Evaluacion Parcial 3).",
        version = "1.0"))
@SecurityScheme(
        name = "bearerAuth",
        type = SecuritySchemeType.HTTP,
        scheme = "bearer",
        bearerFormat = "JWT",
        description = "Pega aqui el token JWT que devuelve POST /api/v1/auth/login")
public class AutoCareApplication {

    public static void main(String[] args) {
        // Spring levanta el servidor HTTP, detecta los componentes
        // del paquete cl.duoc.autocare y se conecta a MongoDB.
        SpringApplication.run(AutoCareApplication.class, args);
    }
}
