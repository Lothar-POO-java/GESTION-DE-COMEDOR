package com.unsch.comedor.adapter.out.memory;

import com.unsch.comedor.application.port.out.Reloj;
import java.time.LocalTime;

public class RelojMem implements Reloj {
    private LocalTime horaActual = LocalTime.of(7, 0);

    @Override
    public LocalTime getHoraActual() {
        return horaActual;
    }

    @Override
    public void setHoraActual(int hora) {
        this.horaActual = LocalTime.of(hora, 0);
    }
}