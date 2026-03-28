package com.mycompany.empresariales;

public class Nino {

    private String nombre;
    private int edad;
    private double estatura;
    private String posicion;
    private int puntosAnotados;

    public Nino(String nombre, int edad, double estatura, String posicion, int puntosAnotados) {
        this.nombre = nombre;
        this.edad = edad;
        this.estatura = estatura;
        this.posicion = posicion;
        this.puntosAnotados = puntosAnotados;
    }

    // Getters & Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getEdad() { return edad; }
    public void setEdad(int edad) { this.edad = edad; }

    public double getEstatura() { return estatura; }
    public void setEstatura(double estatura) { this.estatura = estatura; }

    public String getPosicion() { return posicion; }
    public void setPosicion(String posicion) { this.posicion = posicion; }

    public int getPuntosAnotados() { return puntosAnotados; }
    public void setPuntosAnotados(int puntosAnotados) { this.puntosAnotados = puntosAnotados; }

    // 5 métodos
    public void lanzarBalon() {
        System.out.println(nombre + " lanza el balón al aro.");
    }

    public void anotar(int puntos) {
        puntosAnotados += puntos;
        System.out.println(nombre + " anotó " + puntos + " puntos. Total: " + puntosAnotados);
    }

    public void driblar() {
        System.out.println(nombre + " está dribblando el balón.");
    }

    public void cambiarPosicion(String nuevaPosicion) {
        this.posicion = nuevaPosicion;
        System.out.println(nombre + " cambió de posición a: " + nuevaPosicion);
    }

    public void mostrarInfo() {
        System.out.println("Jugador: " + nombre + ", Edad: " + edad + ", Estatura: " + estatura + "m, Posición: " + posicion);
    }
}
