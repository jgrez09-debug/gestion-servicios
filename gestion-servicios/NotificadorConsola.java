/**
 * Implementación concreta de Notificador.
 * Muestra la notificación en consola.
 *
 * @author Jonathan Alexis Grez Parada
 */
public class NotificadorConsola implements Notificador {

    /**
     * Imprime en consola el aviso del total mensual al cliente.
     * @param cliente     Nombre del cliente
     * @param totalAPagar Total mensual calculado
     */
    @Override
    public void notificar(String cliente, double totalAPagar) {
        System.out.printf("%n  [NOTIFICACION] %s, su total mensual es: $%.0f%n", cliente, totalAPagar);
    }
}
