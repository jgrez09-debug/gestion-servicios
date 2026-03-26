/**
 * Interfaz Notificador — define el contrato para notificar al cliente.
 * Se usa para aplicar polimorfismo y facilitar los mocks en JUnit.
 *
 * @author Jonathan Alexis Grez Parada
 */
public interface Notificador {

    /**
     * Notifica al cliente con el total mensual a pagar.
     * @param cliente     Nombre del cliente
     * @param totalAPagar Total mensual calculado
     */
    void notificar(String cliente, double totalAPagar);
}
