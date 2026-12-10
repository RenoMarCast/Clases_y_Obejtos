package CONTROLADOR;

import Modelo.CalcularAreas;
import Modelo.Circulo;
import Modelo.Cuadrado;
import Modelo.Triangulo;
import Vista.VistaArea;

public class Controlador_Areas {

    // Opciones del menu (cada una se relaciona con un metodo calcularArea de CalcularAreas)
    private static final String MENU = "Area del circulo,"
            + "Area del cuadrado,"
            + "Area del triangulo,"
            + "Salir";

    public static void menu() {
        // los metodos son de instancia, por eso se crea un objeto
        CalcularAreas calculadora = new CalcularAreas();
        String opcion;

        do {
            opcion = VistaArea.listaDesplegable(MENU);

            switch (opcion) {
                case "Area del circulo": {
                    double radio = VistaArea.leerDoubleRango("Ingresa el radio", 0.1, 100000);
                    Circulo c = new Circulo(radio);
                    VistaArea.imprimirDatos("Radio: " + c.getRadio()
                            + "\nÁrea del círculo: " + String.format("%.2f", calculadora.calcularArea(c)));
                    break;
                }
                case "Area del cuadrado": {
                    double lado = VistaArea.leerDoubleRango("Ingresa el lado", 0.1, 100000);
                    Cuadrado cu = new Cuadrado(lado);
                    VistaArea.imprimirDatos("Lado: " + cu.getLado()
                            + "\nÁrea del cuadrado: " + String.format("%.2f", calculadora.calcularArea(cu)));
                    break;
                }
                case "Area del triangulo": {
                    double base = VistaArea.leerDoubleRango("Ingresa la base", 0.1, 100000);
                    double altura = VistaArea.leerDoubleRango("Ingresa la altura", 0.1, 100000);
                    Triangulo t = new Triangulo(base, altura);
                    VistaArea.imprimirDatos("Base: " + t.getBase() + "\nAltura: " + t.getAltura()
                            + "\nÁrea del triángulo: " + String.format("%.2f", calculadora.calcularArea(t)));
                    break;
                }
                case "Salir":
                    VistaArea.imprimirDatos("Programa terminado.");
                    break;
                default:
                    VistaArea.imprimeError("Opción no válida.");
            }
        } while (!opcion.equals("Salir"));
    }
}