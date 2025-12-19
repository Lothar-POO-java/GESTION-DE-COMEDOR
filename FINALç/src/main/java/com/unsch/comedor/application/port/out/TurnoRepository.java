package com.unsch.comedor.application.port.out;

import com.unsch.comedor.domain.model.Turno;
import java.util.List;

public interface TurnoRepository {
    List<Turno> findAll();
}