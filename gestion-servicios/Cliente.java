import java.util.ArrayList;
import java.util.List;

/**
 * Clase Cliente — representa a un cliente de la empresa.
 * Aplica encapsulamiento y composición (cliente tiene servicios).
 *
 * @author Jonathan Alexis Grez Parada
 */
public class Cliente {

    // Atributos privados (encapsulamiento)
    private String rut;
    private String nombre;
    private List<Servicio> servicios;

    /**
     * Constructor Cliente.
     * @param rut    RUT del cliente
     * @param nombre Nombre completo del cliente
     */
    public Cliente(String rut, String nombre) {
        this.rut      = rut;
        this.nombre   = nombre;
        this.servicios = new ArrayList<>();
    }

    // Getters y Setters
    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Servicio> getServicios() {
        return servicios;
    }

    /**
     * Agrega un servicio a la lista del cliente.
     * @param servicio Servicio a agregar
     */
    public void agregarServicio(Servicio servicio) {
        servicios.add(servicio);
    }

    /**
     * Calcula el total mensual sumando el costo de todos los servicios.
     * Aplica polimorfismo: cada servicio calcula su propio costo.
     * @return total mensual a pagar
     */
    public double calcularTotalMensual() {
        double total = 0;
        for (Servicio s : servicios) {
            total += s.calcularCosto();
        }
        return total;
    }

    /**
     * Muestra un resumen completo del cliente: datos, servicios y total.
     */
    public void mostrarResumen() {
        System.out.println("========================================");
        System.out.println("  RESUMEN DEL CLIENTE");
        System.out.println("========================================");
        System.out.println("  RUT    : " + rut);
        System.out.println("  Nombre : " + nombre);
        System.out.println("----------------------------------------");
        System.out.println("  SERVICIOS CONTRATADOS:");
        if (servicios.isEmpty()) {
            System.out.println("  (sin servicios registrados)");
        } else {
            for (Servicio s : servicios) {
                System.out.println(s.toString());
            }
        }
        System.out.println("----------------------------------------");
        System.out.printf("  TOTAL MENSUAL: $%.0f%n", calcularTotalMensual());
        System.out.println("========================================");
    }
}
