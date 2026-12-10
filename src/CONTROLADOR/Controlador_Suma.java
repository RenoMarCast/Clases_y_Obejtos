//package CONTROLADOR;
//
//import Modelo.Sumas;
//import Vista.Vista;
//
//public class Controlador_Suma {
//
//    // Opciones del menu (cada una se relaciona con un metodo sumar de la clase Sumas)
//    private static final String MENU = "Suma dos bytes,"
//            + "Suma un byte y dos int,"
//            + "Suma dos float,"
//            + "Suma float byte e int,"
//            + "Suma byte short e int,"
//            + "Salir";
//
//    public static void menu() {
//        String opcion;
//        do {
//            opcion = Vista.listaDesplegable(MENU); // tambien sirve Vista.botonOpciones(MENU)
//
//            switch (opcion) {
//                case "Suma dos bytes": {
//                    byte a = Vista.leerByte("Ingresa el primer byte");
//                    byte b = Vista.leerByte("Ingresa el segundo byte");
//                    // sumar(byte, byte) regresa un byte: si se pasa de rango daria un resultado incorrecto
//                    if (a + b > Byte.MAX_VALUE || a + b < Byte.MIN_VALUE) {
//                        Vista.imprimeError("La suma de " + a + " + " + b + " se sale del rango de un byte ("
//                                + Byte.MIN_VALUE + " a " + Byte.MAX_VALUE + ").");
//                    } else {
//                        Vista.imprimirDatos("Suma de dos bytes:\n" + a + " + " + b + " = " + Sumas.sumar(a, b));
//                    }
//                    break;
//                }
//                case "Suma un byte y dos int": {
//                    byte a = Vista.leerByte("Ingresa un byte");
//                    int b = Vista.leerInt("Ingresa el primer int");
//                    int c = Vista.leerInt("Ingresa el segundo int");
//                    Vista.imprimirDatos("Suma de un byte y dos int:\n" + a + " + " + b + " + " + c
//                            + " = " + Sumas.sumar(a, b, c));
//                    break;
//                }
//                case "Suma dos float": {
//                    float a = Vista.leerFloat("Ingresa el primer float");
//                    float b = Vista.leerFloat("Ingresa el segundo float");
//                    Vista.imprimirDatos("Suma de dos float:\n" + a + " + " + b + " = " + Sumas.sumar(a, b));
//                    break;
//                }
//                case "Suma float byte e int": {
//                    float a = Vista.leerFloat("Ingresa un float");
//                    byte b = Vista.leerByte("Ingresa un byte");
//                    int c = Vista.leerInt("Ingresa un int");
//                    Vista.imprimirDatos("Suma de float, byte e int:\n" + a + " + " + b + " + " + c
//                            + " = " + Sumas.sumar(a, b, c));
//                    break;
//                }
//                case "Suma byte short e int": {
//                    byte a = Vista.leerByte("Ingresa un byte");
//                    short b = Vista.leerShort("Ingresa un short");
//                    int c = Vista.leerInt("Ingresa un int");
//                    Vista.imprimirDatos("Suma de byte, short e int:\n" + a + " + " + b + " + " + c
//                            + " = " + Sumas.sumar(a, b, c));
//                    break;
//                }
//                case "Salir":
//                    Vista.imprimirDatos("Programa terminado.");
//                    break;
//                default:
//                    Vista.imprimeError("Opción no válida.");
//            }
//        } while (!opcion.equals("Salir"));
//    }
//}