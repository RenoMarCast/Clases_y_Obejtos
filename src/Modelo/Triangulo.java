package Modelo;

public class Triangulo {
    // ATRIBUTOS (privados)
    private double base;
    private double altura;

    // CONSTRUCTOR
    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    // ENCAPSULAMIENTO (getters y setters)
    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
}