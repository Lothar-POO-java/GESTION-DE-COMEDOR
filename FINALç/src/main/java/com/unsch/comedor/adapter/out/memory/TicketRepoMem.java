package com.unsch.comedor.adapter.out.memory;

import com.unsch.comedor.application.port.out.TicketRepository;
import com.unsch.comedor.domain.model.Ticket;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TicketRepoMem implements TicketRepository {
    private final List<Ticket> tickets = new ArrayList<>();

    @Override
    public void guardar(Ticket ticket) {
        tickets.add(ticket);
    }

    @Override
    public List<Ticket> buscarPorEstudiante(String codigoEstudiante) {
        return tickets.stream()
                .filter(t -> t.getUsuario().getCodigo().equals(codigoEstudiante))
                .collect(Collectors.toList());
    }
}