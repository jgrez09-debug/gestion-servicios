/**
 * Clase Television — extiende Servicio.
 * Aplica descuento si el plan es básico, cargo extra si es premium.
 *
 * @author Jonathan Alexis Grez Parada
 */
public class Television extends Servicio {

    private String plan; // "basico", "estandar", "premium"
    private static final double CARGO_PREMIUM   =  4000.0;
    private static final double DESCUENTO_BASICO = 1000.0;

    /**
     * Constructor Television.
     * @param costoMensual Costo base mensual
     * @param plan         Tipo de plan: basico, estandar o premium
     */
    public Television(double costoMensual, String plan) {
        super("Television", costoMensual);
        this.plan = plan.toLowerCase();
    }

    public String getPlan() {
        return plan;
    }

    public void setPlan(String plan) {
        this.plan = plan.toLowerCase();
    }

    /**
     * Calcula el costo del servicio de Televisión.
     * Plan premium: agrega cargo extra.
     * Plan básico: aplica descuento.
     * @return costo final calculado
     */
    @Override
    public double calcularCosto() {
        switch (plan) {
            case "premium":
                return getCostoMensual() + CARGO_PREMIUM;
            case "basico":
                return getCostoMensual() - DESCUENTO_BASICO;
            default:
                return getCostoMensual();
        }
    }

    @Override
    public String toString() {
        return String.format("  - Television plan %s: $%.0f", plan, calcularCosto());
    }
}
