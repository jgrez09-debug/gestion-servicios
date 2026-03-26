/**
 * Clase Telefonia — extiende Servicio.
 * Agrega cargo adicional si el plan incluye llamadas internacionales.
 *
 * @author Jonathan Alexis Grez Parada
 */
public class Telefonia extends Servicio {

    private boolean incluyeInternacional;
    private static final double CARGO_INTERNACIONAL = 3000.0;

    /**
     * Constructor Telefonia.
     * @param costoMensual         Costo base mensual
     * @param incluyeInternacional Si incluye llamadas internacionales
     */
    public Telefonia(double costoMensual, boolean incluyeInternacional) {
        super("Telefonia", costoMensual);
        this.incluyeInternacional = incluyeInternacional;
    }

    public boolean isIncluyeInternacional() {
        return incluyeInternacional;
    }

    public void setIncluyeInternacional(boolean incluyeInternacional) {
        this.incluyeInternacional = incluyeInternacional;
    }

    /**
     * Calcula el costo del servicio de Telefonía.
     * Si incluye internacional, agrega cargo adicional.
     * @return costo final calculado
     */
    @Override
    public double calcularCosto() {
        if (incluyeInternacional) {
            return getCostoMensual() + CARGO_INTERNACIONAL;
        }
        return getCostoMensual();
    }

    @Override
    public String toString() {
        String tipo = incluyeInternacional ? "con Internacional" : "solo Nacional";
        return String.format("  - Telefonia (%s): $%.0f", tipo, calcularCosto());
    }
}
