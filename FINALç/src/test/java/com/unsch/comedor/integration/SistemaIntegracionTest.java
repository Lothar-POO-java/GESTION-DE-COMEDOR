package com.unsch.comedor.integration;

import com.unsch.comedor.adapter.out.memory.*;
import com.unsch.comedor.adapter.out.payment.PagoYapeSimulado;
import com.unsch.comedor.application.service.*;
import com.unsch.comedor.domain.model.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class SistemaIntegracionTest {

    // Componentes del Sistema (Simulando lo que hace el Bootstrap)
    private UsuarioRepoMem usuarioRepo;
    private TurnoRepoMem turnoRepo;
    private TicketRepoMem ticketRepo;
    private RelojMem reloj;
    private LoginService loginService;
    private CompraService compraService;
    private AdminService adminService;

    // Mock de pasarela para evitar ventana emergente en tests
    static class MockPasarela extends PagoYapeSimulado {
        @Override
        public String procesarPago(double monto) {
            return "OP-TEST-AUTO"; // Simula pago exitoso siempre
        }
    }

    @BeforeEach
    void setUp() {
        usuarioRepo = new UsuarioRepoMem();
        turnoRepo = new TurnoRepoMem();
        ticketRepo = new TicketRepoMem();
        reloj = new RelojMem();

        loginService = new LoginService(usuarioRepo);
        compraService = new CompraService(turnoRepo, ticketRepo, reloj, new MockPasarela());
        adminService = new AdminService(turnoRepo, reloj);
    }

    // Escenario 1: Login y Ruteo
    @Test
    void testLoginYRuteoDeRoles() {
        Usuario estudiante = loginService.autenticar("1001", "1234");
        assertTrue(estudiante instanceof Estudiante, "Debe ser instancia de Estudiante");

        Usuario admin = loginService.autenticar("admin", "admin");
        assertTrue(admin instanceof Administrador, "Debe ser instancia de Administrador");

        assertNull(loginService.autenticar("erroneo", "clave"), "Debe fallar con credenciales malas");
    }

    // Escenario 2: Compra Completa (Flujo Estudiante)
    @Test
    void testFlujoCompraCompleto() {
        Estudiante est = (Estudiante) loginService.autenticar("1001", "1234");
        Turno desayuno = turnoRepo.findAll().get(0); // Desayuno 6-8 (Venta 5am)
        int stockInicial = desayuno.getStock();

        // 1. Simular hora correcta (05:00 AM)
        reloj.setHoraActual(5);

        // 2. Ejecutar compra
        Ticket ticket = compraService.comprarTicketUnitario(est, desayuno);

        // 3. Verificaciones
        assertNotNull(ticket, "El ticket debe generarse");
        assertEquals(stockInicial - 1, desayuno.getStock(), "El stock debe disminuir");
        assertTrue(ticket instanceof TicketUnitario);
    }

    // Escenario 3: Gestion Administrativa
    @Test
    void testFlujoAdministradorStock() {
        // Login Admin
        Administrador admin = (Administrador) loginService.autenticar("admin", "admin");
        assertNotNull(admin);

        // Verificar stock actual
        Turno almuerzo = turnoRepo.findAll().get(1);
        int stockAntes = almuerzo.getStock();

        // Reponer Stock (+50)
        adminService.reponerStock(1, 50); // Indice 1 = Almuerzo

        // Validar
        assertEquals(stockAntes + 50, almuerzo.getStock(), "El stock debe aumentar en 50");
    }
}