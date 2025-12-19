package com.unsch.comedor.domain.model;

public class TicketUnitario extends Ticket {
    private String nombreTurno;

    public TicketUnitario(String id, Usuario u, double monto, String turno, String metodo, String codOp) {
        super(id, u, monto, metodo, codOp);
        this.nombreTurno = turno;
    }

    @Override
    public String getDetalleFormateado() {
        return "************************************\n" +
               "    UNSCH - TICKET ELECTRÓNICO      \n" +
               "************************************\n" +
               "ALUMNO   : " + usuario.getNombre() + "\n" +
               "CÓDIGO   : " + usuario.getCodigo() + "\n" +
               "TURNO    : " + nombreTurno + "\n" +
               "FECHA    : " + getFechaStr() + "\n" +
               "------------------------------------\n" +
               "PAGO     : " + metodoPago + "\n" +
               "NRO. OP  : " + codigoOperacion + "\n" +
               "TOTAL    : S/ " + String.format("%.2f", montoPagado) + "\n" +
               "************************************\n" +
               " ESTADO  : PAGADO / VERIFICADO\n";
    }
}