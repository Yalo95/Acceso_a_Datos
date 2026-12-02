package Practica2_Tema2.vista;

import javax.swing.*;
import java.awt.*;

public class VentanaGestionDatos extends JFrame {
    private JPanel panel = new JPanel();
    private JButton gestionBd;
    private JButton gestionDatos;
    private JButton salir;

    public VentanaGestionDatos()  {
        setTitle("Ventana Gestión de Datos");
        setSize(400, 300);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setLocationRelativeTo(null);
    }
}
