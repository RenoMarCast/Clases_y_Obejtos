package VISTA;

import javax.swing.*;

public class VistaArea {

    private String pedirNoVacio(String msje, String titulo) {
        while (true) {
            String texto = JOptionPane.showInputDialog(null, msje, titulo, JOptionPane.QUESTION_MESSAGE);
            if (texto == null || texto.isBlank()) {
                imprimeError("El campo no puede quedar vacío.");
            } else {
                return texto.trim();
            }
        }
    }

    public double leerDouble(String msje) {
        while (true) {
            try {
                double valor = Double.parseDouble(pedirNoVacio(msje, "Double"));
                if (Double.isNaN(valor) || Double.isInfinite(valor)) {
                    throw new NumberFormatException();
                }
                return valor;
            } catch (NumberFormatException e) {
                imprimeError("Solo se admiten números válidos (ej. 85.5).");
            }
        }
    }

    public double leerDoubleRango(String msje, double min, double max) {
        while (true) {
            double valor = leerDouble(msje + " (" + min + " a " + max + ")");
            if (valor >= min && valor <= max) {
                return valor;
            }
            imprimeError("El valor debe estar entre " + min + " y " + max);
        }
    }

    public void imprimeError(String msje) {
        JOptionPane.showMessageDialog(null, msje, "ERROR!", JOptionPane.ERROR_MESSAGE);
    }

    public void imprimirDatos(String msje) {
        JOptionPane.showMessageDialog(null, msje, "Salida", JOptionPane.INFORMATION_MESSAGE);
    }

    public String botonOpciones(String menu) {
        String valores[] = menu.split(",");
        int n = JOptionPane.showOptionDialog(null, "SELECCIONA CLICK", "MENU",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, valores, valores[0]);
        return (n >= 0) ? valores[n] : "Salir";
    }
}