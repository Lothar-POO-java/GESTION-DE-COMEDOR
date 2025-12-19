package com.unsch.comedor.domain.model;

public class Usuario {
    protected String codigo;
    protected String nombre;
    protected String password;

    public Usuario(String codigo, String nombre, String password) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.password = password;
    }

    public String getNombre() { return nombre; }
    public String getCodigo() { return codigo; }

    public boolean validarCredenciales(String user, String pass) {
        return this.codigo.equals(user) && this.password.equals(pass);
    }
}