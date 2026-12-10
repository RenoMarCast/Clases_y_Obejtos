package Modelo;

public class TarifaEstacionamiento {

    // 1) Calcula con la tarifa base ($20 por hora)
    public static double calcularImporte(byte horas) {
        return horas * 20;
    }

    // 2) Calcula con la tarifa que se recibe
    public static double calcularImporte(byte horas, double tarifaPorHora) {
        return horas * tarifaPorHora;
    }

    // 3) Calcula con la tarifa recibida y aplica el descuento (en porcentaje)
    public static double calcularImporte(byte horas, double tarifaPorHora, double descuentoPorcentaje) {
        double importe = horas * tarifaPorHora;
        double descuento = importe * descuentoPorcentaje / 100;
        return importe - descuento;
    }
}