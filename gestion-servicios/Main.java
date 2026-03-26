import java.util.Scanner;

/**
 * Clase principal — punto de entrada de la aplicación.
 * Gestiona el menú de consola e interacción con el usuario.
 * Aplica SRP: solo coordina el flujo principal.
 *
 * @author Jonathan Alexis Grez Parada
 * Evaluación Final Módulo 4 — Kibernum IT Academy
 */
public class Main {

    private static GestorClientes gestor     = new GestorClientes();
    private static Notificador    notificador = new NotificadorConsola();
    private static Scanner        scanner     = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("========================================");
        System.out.println("   SISTEMA DE GESTION DE SERVICIOS");
        System.out.println("   Empresa TeleCom Chile");
        System.out.println("========================================");

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("  Ingrese opcion: ");

            switch (opcion) {
                case 1: registrarCliente();     break;
                case 2: agregarServicio();       break;
                case 3: mostrarResumenCliente(); break;
                case 4: gestor.listarClientes(); break;
                case 5: notificarCliente();      break;
                case 0:
                    System.out.println("\n  Cerrando sistema. Hasta luego!");
                    break;
                default:
                    System.out.println("\n  Opcion no valida. Intente nuevamente.");
            }
        } while (opcion != 0);

        scanner.close();
    }

    // ── Menú principal ──────────────────────────────────────
    private static void mostrarMenu() {
        System.out.println("\n----------------------------------------");
        System.out.println("  MENU PRINCIPAL");
        System.out.println("----------------------------------------");
        System.out.println("  1. Registrar nuevo cliente");
        System.out.println("  2. Agregar servicio a cliente");
        System.out.println("  3. Ver resumen de cliente");
        System.out.println("  4. Listar todos los clientes");
        System.out.println("  5. Notificar total a cliente");
        System.out.println("  0. Salir");
        System.out.println("----------------------------------------");
    }

    // ── Opción 1: Registrar cliente ──────────────────────────
    private static void registrarCliente() {
        System.out.println("\n  -- REGISTRAR CLIENTE --");
        System.out.print("  RUT (ej: 12345678-9): ");
        String rut = scanner.nextLine().trim();

        if (gestor.buscarPorRut(rut) != null) {
            System.out.println("  ERROR: Ya existe un cliente con ese RUT.");
            return;
        }

        System.out.print("  Nombre completo: ");
        String nombre = scanner.nextLine().trim();

        Cliente nuevo = new Cliente(rut, nombre);
        gestor.registrarCliente(nuevo);
    }

    // ── Opción 2: Agregar servicio ────────────────────────────
    private static void agregarServicio() {
        System.out.println("\n  -- AGREGAR SERVICIO --");
        System.out.print("  RUT del cliente: ");
        String rut    = scanner.nextLine().trim();
        Cliente cliente = gestor.buscarPorRut(rut);

        if (cliente == null) {
            System.out.println("  ERROR: Cliente no encontrado.");
            return;
        }

        System.out.println("  Tipo de servicio:");
        System.out.println("    1. Internet");
        System.out.println("    2. Telefonia");
        System.out.println("    3. Television");
        int tipo = leerEntero("  Seleccione: ");

        switch (tipo) {
            case 1:
                double costoNet = leerDouble("  Costo mensual base ($): ");
                int    velocidad = leerEntero("  Velocidad en Mbps: ");
                cliente.agregarServicio(new Internet(costoNet, velocidad));
                System.out.println("  Servicio Internet agregado.");
                break;
            case 2:
                double costoTel = leerDouble("  Costo mensual base ($): ");
                System.out.print("  Incluye llamadas internacionales? (s/n): ");
                boolean internacional = scanner.nextLine().trim().equalsIgnoreCase("s");
                cliente.agregarServicio(new Telefonia(costoTel, internacional));
                System.out.println("  Servicio Telefonia agregado.");
                break;
            case 3:
                double costoTv = leerDouble("  Costo mensual base ($): ");
                System.out.print("  Plan (basico/estandar/premium): ");
                String plan = scanner.nextLine().trim();
                cliente.agregarServicio(new Television(costoTv, plan));
                System.out.println("  Servicio Television agregado.");
                break;
            default:
                System.out.println("  Tipo de servicio no valido.");
        }
    }

    // ── Opción 3: Mostrar resumen ─────────────────────────────
    private static void mostrarResumenCliente() {
        System.out.print("\n  RUT del cliente: ");
        String rut    = scanner.nextLine().trim();
        Cliente cliente = gestor.buscarPorRut(rut);

        if (cliente == null) {
            System.out.println("  ERROR: Cliente no encontrado.");
            return;
        }
        cliente.mostrarResumen();
    }

    // ── Opción 5: Notificar cliente ───────────────────────────
    private static void notificarCliente() {
        System.out.print("\n  RUT del cliente: ");
        String rut    = scanner.nextLine().trim();
        Cliente cliente = gestor.buscarPorRut(rut);

        if (cliente == null) {
            System.out.println("  ERROR: Cliente no encontrado.");
            return;
        }
        notificador.notificar(cliente.getNombre(), cliente.calcularTotalMensual());
    }

    // ── Helpers de lectura segura ─────────────────────────────
    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("  Ingrese un numero entero valido.");
            }
        }
    }

    private static double leerDouble(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            try {
                double valor = Double.parseDouble(scanner.nextLine().trim());
                return valor;
            } catch (NumberFormatException e) {
                System.out.println("  Ingrese un numero valido.");
            }
        }
    }
}
