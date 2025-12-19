package com.unsch.comedor.application.service;

import com.unsch.comedor.application.port.in.CompraUseCase;
import com.unsch.comedor.application.port.out.*;
import com.unsch.comedor.domain.model.*;
import com.unsch.comedor.domain.service.ReglasTurno;

import java.util.List;

public class CompraService implements CompraUseCase {
    private final TurnoRepository turnoRepository;
    private final TicketRepository ticketRepository;
    private final Reloj reloj;
    private final PasarelaPago pasarelaPago;
    private final ReglasTurno reglasTurno;

    public CompraService(TurnoRepository turnoRepository, TicketRepository ticketRepository, Reloj reloj, PasarelaPago pasarelaPago) {
        this.turnoRepository = turnoRepository;
        this.ticketRepository = ticketRepository;
        this.reloj = reloj;
        this.pasarelaPago = pasarelaPago;
        this.reglasTurno = new ReglasTurno();
    }

    @Override
    public List<Turno> obtenerTurnos() {
        return turnoRepository.findAll();
    }

    @Override
    public Ticket comprarTicketUnitario(Estudiante estudiante, Turno turno) {
        if (!reglasTurno.validarCompra(turno, reloj.getHoraActual())) {
            throw new IllegalStateException("Horario no válido o stock agotado.");
        }

        String codOp = pasarelaPago.procesarPago(turno.getPrecio());
        if (codOp != null) {
            turno.descontarStock();
            Ticket ticket = new TicketUnitario(
                "TKT-" + System.currentTimeMillis(),
                estudiante,
                turno.getPrecio(),
                turno.getNombre(),
                "YAPE/PLIN",
                codOp
            );
            ticketRepository.guardar(ticket);
            return ticket;
        }
        return null;
    }

    @Override
    public Ticket comprarPaseSemanal(Estudiante estudiante) {
        double precio = 10.00;
        String codOp = pasarelaPago.procesarPago(precio);

        if (codOp != null) {
            Ticket ticket = new PaseSemanal(
                "SEM-" + System.currentTimeMillis(),
                estudiante,
                precio,
                "YAPE/PLIN",
                codOp
            );
            ticketRepository.guardar(ticket);
            return ticket;
        }
        return null;
    }
}