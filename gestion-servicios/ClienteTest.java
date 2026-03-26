import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Suite de pruebas unitarias para el sistema de gestión de servicios.
 * Aplica enfoque TDD: pruebas escritas primero, código implementado después.
 * Usa @BeforeEach para fixtures y Mockito para simular el Notificador.
 *
 * @author Jonathan Alexis Grez Parada
 */
@ExtendWith(MockitoExtension.class)
class ClienteTest {

    // ── Fixtures (se recrean antes de cada prueba) ──────────
    private Cliente clienteBasico;
    private Cliente clienteConServicios;

    @Mock
    private Notificador notificadorMock;

    /**
     * @BeforeEach: prepara los objetos antes de cada prueba.
     * Garantiza que cada test parte desde un estado limpio.
     */
    @BeforeEach
    void setUp() {
        clienteBasico       = new Cliente("12345678-9", "Juan Perez");
        clienteConServicios = new Cliente("98765432-1", "Ana Gonzalez");

        // Agrega servicios al segundo cliente
        clienteConServicios.agregarServicio(new Internet(25000, 300));   // sin cargo extra
        clienteConServicios.agregarServicio(new Telefonia(15000, false)); // solo nacional
        clienteConServicios.agregarServicio(new Television(20000, "estandar")); // plan estándar
    }

    // ════════════════════════════════════════════════════════
    // PRUEBAS: Cliente
    // ════════════════════════════════════════════════════════

    @Test
    @DisplayName("Cliente se crea con RUT y nombre correctamente")
    void testCreacionCliente() {
        assertEquals("12345678-9", clienteBasico.getRut());
        assertEquals("Juan Perez",  clienteBasico.getNombre());
    }

    @Test
    @DisplayName("Cliente sin servicios tiene total mensual de 0")
    void testClienteSinServiciosTotalCero() {
        assertEquals(0.0, clienteBasico.calcularTotalMensual());
    }

    @Test
    @DisplayName("Se puede agregar un servicio al cliente")
    void testAgregarServicio() {
        clienteBasico.agregarServicio(new Internet(20000, 100));
        assertEquals(1, clienteBasico.getServicios().size());
    }

    @Test
    @DisplayName("Total mensual suma correctamente los costos de todos los servicios")
    void testTotalMensualConTresServicios() {
        // Internet 300 Mbps (sin extra): 25000
        // Telefonia sin internacional:   15000
        // Television estandar:           20000
        // Total esperado:                60000
        assertEquals(60000.0, clienteConServicios.calcularTotalMensual());
    }

    // ════════════════════════════════════════════════════════
    // PRUEBAS: Internet (polimorfismo de calcularCosto)
    // ════════════════════════════════════════════════════════

    @Test
    @DisplayName("Internet bajo 500 Mbps no agrega cargo extra")
    void testInternetSinCargoExtra() {
        Internet internet = new Internet(25000, 300);
        assertEquals(25000.0, internet.calcularCosto());
    }

    @Test
    @DisplayName("Internet sobre 500 Mbps agrega cargo extra de $5000")
    void testInternetConCargoExtra() {
        Internet internet = new Internet(25000, 600);
        assertEquals(30000.0, internet.calcularCosto());
    }

    @Test
    @DisplayName("Internet exactamente en 500 Mbps no agrega cargo extra")
    void testInternetExactamente500Mbps() {
        Internet internet = new Internet(25000, 500);
        assertEquals(25000.0, internet.calcularCosto());
    }

    // ════════════════════════════════════════════════════════
    // PRUEBAS: Telefonia
    // ════════════════════════════════════════════════════════

    @Test
    @DisplayName("Telefonia sin internacional no agrega cargo")
    void testTelefoniaSinInternacional() {
        Telefonia tel = new Telefonia(15000, false);
        assertEquals(15000.0, tel.calcularCosto());
    }

    @Test
    @DisplayName("Telefonia con internacional agrega cargo de $3000")
    void testTelefoniaConInternacional() {
        Telefonia tel = new Telefonia(15000, true);
        assertEquals(18000.0, tel.calcularCosto());
    }

    // ════════════════════════════════════════════════════════
    // PRUEBAS: Television
    // ════════════════════════════════════════════════════════

    @Test
    @DisplayName("Television plan basico aplica descuento de $1000")
    void testTelevisionPlanBasico() {
        Television tv = new Television(20000, "basico");
        assertEquals(19000.0, tv.calcularCosto());
    }

    @Test
    @DisplayName("Television plan estandar no modifica el costo")
    void testTelevisionPlanEstandar() {
        Television tv = new Television(20000, "estandar");
        assertEquals(20000.0, tv.calcularCosto());
    }

    @Test
    @DisplayName("Television plan premium agrega cargo de $4000")
    void testTelevisionPlanPremium() {
        Television tv = new Television(20000, "premium");
        assertEquals(24000.0, tv.calcularCosto());
    }

    // ════════════════════════════════════════════════════════
    // PRUEBAS: Mock Notificador
    // ════════════════════════════════════════════════════════

    @Test
    @DisplayName("Notificador es invocado con nombre y total correcto")
    void testNotificadorEsInvocado() {
        double total = clienteConServicios.calcularTotalMensual();

        // Invocar el notificador mock
        notificadorMock.notificar(clienteConServicios.getNombre(), total);

        // Verificar que fue llamado exactamente una vez con los parámetros correctos
        verify(notificadorMock, times(1))
            .notificar("Ana Gonzalez", 60000.0);
    }

    @Test
    @DisplayName("Notificador no es invocado si no se llama explicitamente")
    void testNotificadorNoInvocadoSinLlamar() {
        // No se llama al notificador en este test
        verifyNoInteractions(notificadorMock);
    }

    // ════════════════════════════════════════════════════════
    // PRUEBAS: GestorClientes
    // ════════════════════════════════════════════════════════

    @Test
    @DisplayName("GestorClientes registra y recupera cliente por RUT")
    void testGestorRegistraYBuscaCliente() {
        GestorClientes gestor = new GestorClientes();
        gestor.registrarCliente(clienteBasico);

        Cliente encontrado = gestor.buscarPorRut("12345678-9");
        assertNotNull(encontrado);
        assertEquals("Juan Perez", encontrado.getNombre());
    }

    @Test
    @DisplayName("GestorClientes retorna null si el RUT no existe")
    void testGestorRetornaNullSiRutNoExiste() {
        GestorClientes gestor = new GestorClientes();
        assertNull(gestor.buscarPorRut("00000000-0"));
    }

    @Test
    @DisplayName("GestorClientes lista correctamente el total de clientes")
    void testGestorListaClientes() {
        GestorClientes gestor = new GestorClientes();
        gestor.registrarCliente(clienteBasico);
        gestor.registrarCliente(clienteConServicios);
        assertEquals(2, gestor.getClientes().size());
    }
}
