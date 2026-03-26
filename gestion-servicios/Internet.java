/**
 * Clase Internet — extiende Servicio.
 * Aplica cargo adicional si la velocidad supera los 500 Mbps.
 *
 * @author Jonathan Alexis Grez Parada
 */
public class Internet extends Servicio {

    private int velocidadMbps;
    private static final double CARGO_EXTRA_ALTA_VELOCIDAD = 5000.0;
    private static final int    LIMITE_VELOCIDAD_NORMAL    = 500;

    /**
     * Constructor Internet.
     * @param costoMensual  Costo base mensual
     * @param velocidadMbps Velocidad contratada en Mbps
     */
    public Internet(double costoMensual, int velocidadMbps) {
        super("Internet", costoMensual);
        this.velocidadMbps = velocidadMbps;
    }

    public int getVelocidadMbps() {
        return velocidadMbps;
    }

    public void setVelocidadMbps(int velocidadMbps) {
        this.velocidadMbps = velocidadMbps;
    }

    /**
     * Calcula el costo del servicio de Internet.
     * Si la velocidad supera 500 Mbps, se agrega un cargo extra.
     * @return costo final calculado
     */
    @Override
    public double calcularCosto() {
        if (velocidadMbps > LIMITE_VELOCIDAD_NORMAL) {
            return getCostoMensual() + CARGO_EXTRA_ALTA_VELOCIDAD;
        }
        return getCostoMensual();
    }

    @Override
    public String toString() {
        return String.format("  - Internet %d Mbps: $%.0f", velocidadMbps, calcularCosto());
    }
}
