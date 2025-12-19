package com.unsch.comedor.domain.model;

public class PaseSemanal extends Ticket {
    public PaseSemanal(String id, Usuario u, double monto, String metodo, String codOp) {
        super(id, u, monto, metodo, codOp);
    }

    @Override
    public String getDetalleFormateado() {
        return "************************************\n" +
               "      UNSCH - PASE SEMANAL          \n" +
               "************************************\n" +
               "ALUMNO   : " + usuario.getNombre() + "\n" +
               "CÓDIGO   : " + usuario.getCodigo() + "\n" +
               "VIGENCIA : LUNES A VIERNES\n" +
               "EMISIÓN  : " + getFechaStr() + "\n" +
               "------------------------------------\n" +
               "PAGO     : " + metodoPago + "\n" +
               "NRO. OP  : " + codigoOperacion + "\n" +
               "TOTAL    : S/ " + String.format("%.2f", montoPagado) + "\n" +
               "************************************\n";
    }
}