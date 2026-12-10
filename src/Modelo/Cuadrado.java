package Modelo;

public class Cuadrado {
    // ATRIBUTOS (privados)
    private double lado;

    // CONSTRUCTOR
    public Cuadrado(double lado) {
        this.lado = lado;
    }

    // ENCAPSULAMIENTO (getter y setter)
    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }
}