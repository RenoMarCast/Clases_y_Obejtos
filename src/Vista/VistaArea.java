package Vista;

import javax.swing.*;

public class VistaArea {
    // VISTA: solo entradas y salidas con ventanas emergentes (JOptionPane)

    private static String pedirNoVacio(String msje, String titulo) {
        while (true) {
            String texto = JOptionPane.showInputDialog(null, msje, titulo, JOptionPane.QUESTION_MESSAGE);
            if (texto == null || texto.isBlank()) {
                imprimeError("El campo no puede quedar vacío.");
            } else {
                return texto.trim();
            }
        }
    }

    // ---------- Entrada de datos ----------
    public static double leerDouble(String msje) {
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

    /** Double dentro de un rango (para no aceptar medidas de 0 o negativas). */
    public static double leerDoubleRango(String msje, double min, double max) {
        while (true) {
            double valor = leerDouble(msje + " (" + min + " a " + max + ")");
            if (valor >= min && valor <= max) {
                return valor;
            }
            imprimeError("El valor debe estar entre " + min + " y " + max);
        }
    }

    // ---------- Mensaje de error ----------
    public static void imprimeError(String msje) {
        JOptionPane.showMessageDialog(null, msje, "ERROR!", JOptionPane.ERROR_MESSAGE);
    }

    // ---------- Salida de datos ----------
    public static void imprimirDatos(String msje) {
        JOptionPane.showMessageDialog(null, msje, "Salida", JOptionPane.INFORMATION_MESSAGE);
    }

    // ---------- Seleccionar: lista desplegable ----------
    public static String listaDesplegable(String menu) {
        String valores[] = menu.split(",");
        String res = (String) JOptionPane.showInputDialog(null, "Selecciona una opcion de la lista: ", "M E N U",
                JOptionPane.QUESTION_MESSAGE, null, valores, valores[0]);
        return (res == null) ? "Salir" : res;
    }

    // ---------- Seleccionar: botones ----------
    public static String botonOpciones(String menu) {
        String valores[] = menu.split(",");
        int n = JOptionPane.showOptionDialog(null, "M E N U", "SELECCIONA DANDO CLICK-BOTÓN",
                JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, valores, valores[0]);
        return (n >= 0) ? valores[n] : "Salir";
    }
}