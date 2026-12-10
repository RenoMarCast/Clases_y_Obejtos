package Modelo;

public class Circulo {
    // ATRIBUTOS (privados)
    private double radio;

    // CONSTRUCTOR
    public Circulo(double radio) {
        this.radio = radio;
    }

    // ENCAPSULAMIENTO (getter y setter)
    public double getRadio() {
        return radio;
    }

    public void setRadio(double radio) {
        this.radio = radio;
    }
}