package com.unsch.comedor.application.port.out;

public interface PasarelaPago {
    // Retorna el código de operación si es exitoso, null si falla o cancela
    String procesarPago(double monto);
}