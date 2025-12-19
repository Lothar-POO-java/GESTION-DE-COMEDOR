package com.unsch.comedor.adapter.out.memory;

import com.unsch.comedor.application.port.out.TurnoRepository;
import com.unsch.comedor.domain.model.Turno;
import java.util.ArrayList;
import java.util.List;

public class TurnoRepoMem implements TurnoRepository {
    private final List<Turno> turnos = new ArrayList<>();

    public TurnoRepoMem() {
        turnos.add(new Turno("DESAYUNO", 6, 8, 0.50, 50));
        turnos.add(new Turno("ALMUERZO", 12, 14, 1.50, 100));
        turnos.add(new Turno("CENA", 18, 20, 1.00, 80));
    }

    @Override
    public List<Turno> findAll() {
        return turnos;
    }
}