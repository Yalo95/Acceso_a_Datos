package Practica2_Tema2.vista;

import javax.swing.*;

public class EntradaDatos {
    //Centraliza toda la comunicación con el usuario mediante ventanas emergentes (JOptionPane).
    // Así las demás ventanas no repiten código y todos los mensajes tienen el mismo aspecto.
    private static EntradaDatos entradaDatos;

    private EntradaDatos() {
    }
    public static  EntradaDatos getInstance() {
        if(entradaDatos == null){
            entradaDatos = new EntradaDatos();
        }
        return entradaDatos;
    }
    public void mostrarMensaje(String mensaje){ // Muestra un aviso informativo al usuario
        JOptionPane.showMessageDialog(null, mensaje, "Información", JOptionPane.INFORMATION_MESSAGE);
    }
    public void mostrarError(String mensaje){ // Muestra un mensaje con icono de error.
        JOptionPane.showMessageDialog(null, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
    // Pide un texto al usuario y no lo acepta vacío ni con solo espacios: muestra un error y lo vuelve a pedir.
    //Devuelve el texto sin espacios sobrantes. Si el usuario pulsa Cancelar, devuelve null para que quien lo llame sepa que tiene que anular la operación.
    public String leerTexto(String mensaje){
        while(true){
            String input = JOptionPane.showInputDialog(null, mensaje, "Entrada de texto", JOptionPane.QUESTION_MESSAGE);
            if (input == null){
                return null;
            } else if (input.trim().isEmpty()) {
                mostrarError("Este campo no puede estar vacío.");
            }else{
                return input.trim();
            }
        }
    }
    // Pide un número entero y lo repite hasta que el usuario escriba uno válido, capturando la NumberFormatException.
    //Devuelve Integer y no int porque necesita poder devolver null cuando el usuario cancela, y un int no puede ser null.
    public Integer leerEntero(String mensaje){
        while(true){
            String input = JOptionPane.showInputDialog(null, mensaje, "Entrada de número", JOptionPane.QUESTION_MESSAGE);
            if (input != null) {
                try {
                    return Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    mostrarError("Por favor, introduce un número válido.");
                }
            } else{
                return null;
            }
        }
    }
    public boolean confirmar(String mensaje){ // Muestra una pregunta con botones Sí/No y devuelve true si se pulsa Sí.
        int resultado = JOptionPane.showConfirmDialog(null, mensaje, "Confirmación", JOptionPane.YES_NO_OPTION);
        if (resultado == JOptionPane.YES_OPTION) {
            return true;
        }
        return false;
    }
}
