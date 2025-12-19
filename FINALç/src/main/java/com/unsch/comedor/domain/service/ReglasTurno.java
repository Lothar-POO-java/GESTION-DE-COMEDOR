package com.unsch.comedor.domain.service;

import com.unsch.comedor.domain.model.Turno;
import java.time.LocalTime;

public class ReglasTurno {
    public boolean validarCompra(Turno turno, LocalTime horaActual) {
        return turno.esHoraVenta(horaActual) && turno.hayStock();
    }
}