package com.unsch.comedor.application.service;

import com.unsch.comedor.application.port.in.AdminUseCase;
import com.unsch.comedor.application.port.out.Reloj;
import com.unsch.comedor.application.port.out.TurnoRepository;
import com.unsch.comedor.domain.model.Turno;
import java.time.LocalTime;
import java.util.List;

public class AdminService implements AdminUseCase {
    private final TurnoRepository turnoRepository;
    private final Reloj reloj;

    public AdminService(TurnoRepository turnoRepository, Reloj reloj) {
        this.turnoRepository = turnoRepository;
        this.reloj = reloj;
    }

    @Override
    public List<Turno> obtenerEstadoTurnos() {
        return turnoRepository.findAll();
    }

    @Override
    public void reponerStock(int indiceTurno, int cantidad) {
        List<Turno> turnos = turnoRepository.findAll();
        if (indiceTurno >= 0 && indiceTurno < turnos.size()) {
            turnos.get(indiceTurno).reponerStock(cantidad);
        }
    }

    @Override
    public void adelantarReloj(int hora) {
        reloj.setHoraActual(hora);
    }

    @Override
    public LocalTime obtenerHoraSistema() {
        return reloj.getHoraActual();
    }
}