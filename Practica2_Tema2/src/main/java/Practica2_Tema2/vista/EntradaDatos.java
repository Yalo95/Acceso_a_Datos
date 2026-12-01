package Practica2_Tema2.vista;

import javax.swing.*;
import java.util.jar.JarOutputStream;

public class EntradaDatos {

    private static EntradaDatos entradaDatos;

    private EntradaDatos() {
    }
    public static  EntradaDatos getInstance() {
        if(entradaDatos == null){
            entradaDatos = new EntradaDatos();
        }
        return entradaDatos;
    }
    void mostrarMensaje(String mensaje){
        JOptionPane.showMessageDialog(null, mensaje, "Información", JOptionPane.INFORMATION_MESSAGE);
    }
    void mostrarError(String mensaje){
        JOptionPane.showMessageDialog(null, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
    String leerTexto(String mensaje){
        return JOptionPane.showInputDialog(null, mensaje, "Entrada de texto", JOptionPane.QUESTION_MESSAGE);
    }
    Integer leerEntero(String mensaje){
        String input = JOptionPane.showInputDialog(null, mensaje, "Entrada de número", JOptionPane.QUESTION_MESSAGE);
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "Por favor, introduce un número válido.", "Error", JOptionPane.ERROR_MESSAGE);
            return leerEntero(mensaje);
        }
    }
    int confirmar(String mensaje){
        return JOptionPane.showConfirmDialog(null, mensaje, "Confirmación", JOptionPane.YES_NO_OPTION);
    }
}
