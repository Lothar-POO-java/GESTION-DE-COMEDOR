package com.unsch.comedor.domain.model;

import org.junit.jupiter.api.Test;
import java.time.LocalTime;
import static org.junit.jupiter.api.Assertions.*;

class TurnoTest {

    // Caso de Prueba 1: Regla de horario de venta
    @Test
    void debePermitirVentaUnaHoraAntes() {
        // Turno 12:00 - 14:00, Venta inicia 11:00
        Turno turno = new Turno("Almuerzo", 12, 14, 1.50, 100);

        LocalTime horaVenta = LocalTime.of(11, 0);
        assertTrue(turno.esHoraVenta(horaVenta), "Debería permitir venta a las 11:00");
    }

    @Test
    void noDebePermitirVentaAntesDeHora() {
        Turno turno = new Turno("Almuerzo", 12, 14, 1.50, 100);

        LocalTime horaAntes = LocalTime.of(10, 59);
        assertFalse(turno.esHoraVenta(horaAntes), "No debería permitir venta antes de las 11:00");
    }

    // Caso de Prueba 2: Control de Stock
    @Test
    void debeDescontarStock() {
        Turno turno = new Turno("Cena", 18, 20, 1.00, 10);
        turno.descontarStock();
        assertEquals(9, turno.getStock());
    }

    @Test
    void noDebePermitirVentaSinStock() {
        Turno turno = new Turno("Cena", 18, 20, 1.00, 0); // Stock 0
        assertFalse(turno.hayStock(), "No debería haber stock disponible");
    }
}