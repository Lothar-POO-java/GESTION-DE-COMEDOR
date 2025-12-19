package com.unsch.comedor.domain.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TicketTest {

    @Test
    void testPolimorfismoTickets() {
        Usuario user = new Estudiante("1001", "Test User", "1234");

        // Crear dos tipos de tickets
        Ticket tUnitario = new TicketUnitario("ID1", user, 1.50, "ALMUERZO", "YAPE", "OP1");
        Ticket tSemanal = new PaseSemanal("ID2", user, 10.00, "YAPE", "OP2");

        // Validar que el detalle cambia segun la clase (Polimorfismo)
        String detalleUnitario = tUnitario.getDetalleFormateado();
        String detalleSemanal = tSemanal.getDetalleFormateado();

        assertTrue(detalleUnitario.contains("TICKET ELECTRÓNICO"), "Unitario debe decir Ticket Electronico");
        assertTrue(detalleUnitario.contains("TURNO"), "Unitario debe mostrar el Turno");

        assertTrue(detalleSemanal.contains("PASE SEMANAL"), "Semanal debe decir Pase Semanal");
        assertTrue(detalleSemanal.contains("VIGENCIA"), "Semanal debe mostrar vigencia");
    }
}