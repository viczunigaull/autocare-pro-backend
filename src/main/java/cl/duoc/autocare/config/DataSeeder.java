package cl.duoc.autocare.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import cl.duoc.autocare.model.Producto;
import cl.duoc.autocare.model.Rol;
import cl.duoc.autocare.model.Usuario;
import cl.duoc.autocare.repository.RepositorioProductos;
import cl.duoc.autocare.repository.RepositorioUsuarios;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.List;


@Component
public class DataSeeder implements CommandLineRunner {

    private final RepositorioUsuarios usuarios;
    private final RepositorioProductos productos;
    private final PasswordEncoder passwordEncoder;

    public DataSeeder(RepositorioUsuarios usuarios, RepositorioProductos productos, PasswordEncoder passwordEncoder) {
        this.usuarios = usuarios;
        this.productos = productos;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) {
        sembrarUsuarios();
        sembrarProductos();
    }

    private void sembrarUsuarios() {
        if (usuarios.count() > 0) {
            return;
        }

        Usuario admin = new Usuario();
        admin.setId("u-admin");
        admin.setRut("9.999.999-9");
        admin.setNombre("Administrador");
        admin.setApellidos("AutoCare");
        admin.setCorreo("admin@duoc.cl");
        admin.setPassword(passwordEncoder.encode("Admin123"));
        admin.setCelular("+56987654321");
        admin.setRol(Rol.ADMINISTRADOR);
        admin.setBase(true);

        Usuario vendedor = new Usuario();
        vendedor.setId("u-vendedor");
        vendedor.setRut("11.111.111-1");
        vendedor.setNombre("Vendedor");
        vendedor.setApellidos("AutoCare");
        vendedor.setCorreo("vendedor@profesor.duoc.cl");
        vendedor.setPassword(passwordEncoder.encode("Venta123"));
        vendedor.setCelular("+56998765432");
        vendedor.setRol(Rol.VENDEDOR);
        vendedor.setBase(true);

        Usuario cliente = new Usuario();
        cliente.setId("u-cliente");
        cliente.setRut("12.345.678-5");
        cliente.setNombre("Cliente");
        cliente.setApellidos("AutoCare");
        cliente.setCorreo("cliente@duoc.cl");
        cliente.setPassword(passwordEncoder.encode("Auto123"));
        cliente.setCelular("+56912345678");
        cliente.setRol(Rol.CLIENTE);
        cliente.setBase(true);

        usuarios.saveAll(List.of(admin, vendedor, cliente));
    }

    private void sembrarProductos() {
        if (productos.count() > 0) {
            return;
        }
        try {
            ObjectMapper mapper = new ObjectMapper();
            ClassPathResource recurso = new ClassPathResource("data/productos.json");
            List<Producto> lista = mapper.readValue(
                    recurso.getInputStream(),
                    mapper.getTypeFactory().constructCollectionType(List.class, Producto.class));
            productos.saveAll(lista);
        } catch (Exception e) {
            System.err.println("No se pudo sembrar el catalogo de productos: " + e.getMessage());
        }
    }
}
