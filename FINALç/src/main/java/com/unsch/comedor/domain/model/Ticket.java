package com.unsch.comedor.domain.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public abstract class Ticket {
    protected String idTicket;
    protected Usuario usuario;
    protected double montoPagado;
    protected LocalDateTime fechaEmision;
    protected String metodoPago;
    protected String codigoOperacion;

    public Ticket(String id, Usuario u, double monto, String metodo, String codOp) {
        this.idTicket = id;
        this.usuario = u;
        this.montoPagado = monto;
        this.fechaEmision = LocalDateTime.now();
        this.metodoPago = metodo;
        this.codigoOperacion = codOp;
    }

    public abstract String getDetalleFormateado();

    protected String getFechaStr() {
        return fechaEmision.format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss"));
    }

    public Usuario getUsuario() { return usuario; }
}