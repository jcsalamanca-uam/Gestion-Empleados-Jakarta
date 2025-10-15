package com.ejemplo.modelo;

public class Empleado {
    private String nombre;
    private String apellido;
    private Cargo cargo;

    public Empleado(String nombre, String apellido, Cargo cargo) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cargo = cargo;
    }

    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public Cargo getCargo() { return cargo; }

    public String toString() {
        return nombre + " " + apellido + " - Cargo: " + cargo.getNombre();
    }
}
