package com.unsch.comedor.application.port.out;

import java.time.LocalTime;

public interface Reloj {
    LocalTime getHoraActual();
    void setHoraActual(int hora);
}