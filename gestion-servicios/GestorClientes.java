import java.util.ArrayList;
import java.util.List;

/**
 * GestorClientes — responsable de registrar y buscar clientes.
 * Aplica el Principio de Responsabilidad Única (SRP):
 * esta clase solo gestiona la colección de clientes.
 *
 * @author Jonathan Alexis Grez Parada
 */
public class GestorClientes {

    private List<Cliente> clientes;

    public GestorClientes() {
        this.clientes = new ArrayList<>();
    }

    /**
     * Registra un nuevo cliente en el sistema.
     * @param cliente Cliente a registrar
     */
    public void registrarCliente(Cliente cliente) {
        clientes.add(cliente);
        System.out.println("\n  Cliente '" + cliente.getNombre() + "' registrado correctamente.");
    }

    /**
     * Busca un cliente por su RUT.
     * @param rut RUT del cliente a buscar
     * @return Cliente encontrado o null si no existe
     */
    public Cliente buscarPorRut(String rut) {
        for (Cliente c : clientes) {
            if (c.getRut().equals(rut)) {
                return c;
            }
        }
        return null;
    }

    /**
     * Retorna la lista completa de clientes registrados.
     * @return lista de clientes
     */
    public List<Cliente> getClientes() {
        return clientes;
    }

    /**
     * Lista todos los clientes registrados en consola.
     */
    public void listarClientes() {
        if (clientes.isEmpty()) {
            System.out.println("\n  No hay clientes registrados.");
            return;
        }
        System.out.println("\n  CLIENTES REGISTRADOS:");
        System.out.println("  ----------------------");
        for (Cliente c : clientes) {
            System.out.printf("  RUT: %-12s | Nombre: %s%n", c.getRut(), c.getNombre());
        }
    }
}
