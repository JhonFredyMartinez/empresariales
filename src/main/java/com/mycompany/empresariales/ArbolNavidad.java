package com.mycompany.empresariales;

public class ArbolNavidad {

    private String color;
    private int altura;
    private int cantidadAdornos;
    private String tipoEstrella;
    private boolean tieneluces;

    public ArbolNavidad(String color, int altura, int cantidadAdornos, String tipoEstrella, boolean tieneLuces) {
        this.color = color;
        this.altura = altura;
        this.cantidadAdornos = cantidadAdornos;
        this.tipoEstrella = tipoEstrella;
        this.tieneluces = tieneLuces;
    }

    // Getters & Setters
    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public int getAltura() { return altura; }
    public void setAltura(int altura) { this.altura = altura; }

    public int getCantidadAdornos() { return cantidadAdornos; }
    public void setCantidadAdornos(int cantidadAdornos) { this.cantidadAdornos = cantidadAdornos; }

    public String getTipoEstrella() { return tipoEstrella; }
    public void setTipoEstrella(String tipoEstrella) { this.tipoEstrella = tipoEstrella; }

    public boolean isTieneLuces() { return tieneluces; }
    public void setTieneLuces(boolean tieneLuces) { this.tieneluces = tieneLuces; }

    // 5 métodos
    public void encenderLuces() {
        System.out.println("Las luces del árbol están encendidas.");
    }

    public void agregarAdorno() {
        cantidadAdornos++;
        System.out.println("Se agregó un adorno. Total: " + cantidadAdornos);
    }

    public void quitarAdorno() {
        if (cantidadAdornos > 0) {
            cantidadAdornos--;
            System.out.println("Se quitó un adorno. Total: " + cantidadAdornos);
        }
    }

    public void mostrarInfo() {
        System.out.println("Árbol de Navidad - Color: " + color + ", Altura: " + altura + "cm, Adornos: " + cantidadAdornos);
    }

    public void ponerEstrella(String estrella) {
        this.tipoEstrella = estrella;
        System.out.println("Se puso la estrella: " + estrella);
    }
}
