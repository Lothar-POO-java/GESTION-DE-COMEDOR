package com.unsch.comedor.application.port.in;

import com.unsch.comedor.domain.model.Turno;
import java.time.LocalTime;
import java.util.List;

public interface AdminUseCase {
    List<Turno> obtenerEstadoTurnos();
    void reponerStock(int indiceTurno, int cantidad);
    void adelantarReloj(int hora);
    LocalTime obtenerHoraSistema();
}