package com.unsch.comedor.application.port.out;

import com.unsch.comedor.domain.model.Ticket;
import java.util.List;

public interface TicketRepository {
    void guardar(Ticket ticket);
    List<Ticket> buscarPorEstudiante(String codigoEstudiante);
}