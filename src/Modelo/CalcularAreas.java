package Modelo;

public class CalcularAreas {
    // Sobrecarga de metodos de instancia

    public double calcularArea(Circulo figura) {
        return Math.PI * Math.pow(figura.getRadio(), 2);
    }

    public double calcularArea(Cuadrado figura) {
        return Math.pow(figura.getLado(), 2);
    }

    public double calcularArea(Triangulo figura) {
        return figura.getBase() * figura.getAltura() / 2;
    }
}