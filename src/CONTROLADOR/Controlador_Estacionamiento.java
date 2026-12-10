//package CONTROLADOR;
//
//import Modelo.TarifaEstacionamiento;
//import Vista.Vista;
//
//public class Controlador_Estacionamiento {
//
//    // Cada opcion se relaciona con una version de calcularImporte
//    private static final String MENU = "Con tarifa base,"
//            + "Con tarifa personalizada,"
//            + "Con tarifa y descuento,"
//            + "Salir";
//
//    public static void menu() {
//        // los metodos son static, por eso NO hace falta crear un objeto
//        String opcion;
//
//        do {
//            opcion = Vista.listaDesplegable(MENU);
//
//            switch (opcion) {
//                case "Con tarifa base": {
//                    byte horas = Vista.leerByteRango("Ingresa las horas", (byte) 1, (byte) 127);
//                    double importe = TarifaEstacionamiento.calcularImporte(horas);
//                    Vista.imprimirDatos("Horas: " + horas
//                            + "\nTarifa por hora: $20"
//                            + "\nImporte a pagar: $" + String.format("%.2f", importe));
//                    break;
//                }
//                case "Con tarifa personalizada": {
//                    byte horas = Vista.leerByteRango("Ingresa las horas", (byte) 1, (byte) 127);
//                    double tarifa = Vista.leerDoubleRango("Ingresa la tarifa por hora", 1, 10000);
//                    double importe = TarifaEstacionamiento.calcularImporte(horas, tarifa);
//                    Vista.imprimirDatos("Horas: " + horas
//                            + "\nTarifa por hora: $" + tarifa
//                            + "\nImporte a pagar: $" + String.format("%.2f", importe));
//                    break;
//                }
//                case "Con tarifa y descuento": {
//                    byte horas = Vista.leerByteRango("Ingresa las horas", (byte) 1, (byte) 127);
//                    double tarifa = Vista.leerDoubleRango("Ingresa la tarifa por hora", 1, 10000);
//                    double descuento = Vista.leerDoubleRango("Ingresa el descuento en porcentaje", 0, 100);
//                    double importe = TarifaEstacionamiento.calcularImporte(horas, tarifa, descuento);
//                    Vista.imprimirDatos("Horas: " + horas
//                            + "\nTarifa por hora: $" + tarifa
//                            + "\nDescuento: " + descuento + "%"
//                            + "\nImporte a pagar: $" + String.format("%.2f", importe));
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