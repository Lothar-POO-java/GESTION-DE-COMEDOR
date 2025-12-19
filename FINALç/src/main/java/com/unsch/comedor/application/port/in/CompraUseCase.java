package com.unsch.comedor.application.port.in;

import com.unsch.comedor.domain.model.Estudiante;
import com.unsch.comedor.domain.model.Ticket;
import com.unsch.comedor.domain.model.Turno;
import java.util.List;

public interface CompraUseCase {
    List<Turno> obtenerTurnos();
    Ticket comprarTicketUnitario(Estudiante estudiante, Turno turno);
    Ticket comprarPaseSemanal(Estudiante estudiante);
}