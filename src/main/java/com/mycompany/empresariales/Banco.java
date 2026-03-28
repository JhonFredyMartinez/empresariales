package com.mycompany.empresariales;

public class Banco {

    private String nombre;
    private String ciudad;
    private double capitalTotal;
    private int numeroCuentas;
    private boolean estaAbierto;

    public Banco(String nombre, String ciudad, double capitalTotal, int numeroCuentas, boolean estaAbierto) {
        this.nombre = nombre;
        this.ciudad = ciudad;
        this.capitalTotal = capitalTotal;
        this.numeroCuentas = numeroCuentas;
        this.estaAbierto = estaAbierto;
    }

    // Getters & Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCiudad() { return ciudad; }
    public void setCiudad(String ciudad) { this.ciudad = ciudad; }

    public double getCapitalTotal() { return capitalTotal; }
    public void setCapitalTotal(double capitalTotal) { this.capitalTotal = capitalTotal; }

    public int getNumeroCuentas() { return numeroCuentas; }
    public void setNumeroCuentas(int numeroCuentas) { this.numeroCuentas = numeroCuentas; }

    public boolean isEstaAbierto() { return estaAbierto; }
    public void setEstaAbierto(boolean estaAbierto) { this.estaAbierto = estaAbierto; }

    // 5 métodos
    public void abrirBanco() {
        estaAbierto = true;
        System.out.println("El banco " + nombre + " está abierto.");
    }

    public void cerrarBanco() {
        estaAbierto = false;
        System.out.println("El banco " + nombre + " está cerrado.");
    }

    public void depositarDinero(double monto) {
        capitalTotal += monto;
        System.out.println("Depósito de $" + monto + ". Capital total: $" + capitalTotal);
    }

    public void abrirCuenta() {
        numeroCuentas++;
        System.out.println("Nueva cuenta abierta. Total cuentas: " + numeroCuentas);
    }

    public void mostrarInfo() {
        System.out.println("Banco: " + nombre + ", Ciudad: " + ciudad + ", Capital: $" + capitalTotal + ", Cuentas: " + numeroCuentas);
    }
}
