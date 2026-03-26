/**
 * Clase abstracta que representa un servicio contratado.
 * Aplica encapsulamiento con atributos privados y getters/setters.
 * Cada subclase debe implementar su propia lógica de calcularCosto().
 *
 * @author Jonathan Alexis Grez Parada
 */
public abstract class Servicio {

    // Atributos privados (encapsulamiento)
    private String nombre;
    private double costoMensual;

    /**
     * Constructor de Servicio.
     * @param nombre       Nombre del servicio
     * @param costoMensual Costo base mensual del servicio
     */
    public Servicio(String nombre, double costoMensual) {
        this.nombre       = nombre;
        this.costoMensual = costoMensual;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getCostoMensual() {
        return costoMensual;
    }

    public void setCostoMensual(double costoMensual) {
        this.costoMensual = costoMensual;
    }

    /**
     * Método abstracto que cada subclase debe sobrescribir
     * con su propia lógica de cálculo de costo.
     * @return costo final calculado del servicio
     */
    public abstract double calcularCosto();

    @Override
    public String toString() {
        return String.format("  - %s: $%.0f", nombre, calcularCosto());
    }
}
