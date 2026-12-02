package Practica2_Tema2.vista;

import Practica2_Tema2.conexion.Conexion;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class VentanaPrincipal extends JFrame {

    private JPanel panel = new JPanel();
    private JButton gestionBd;
    private JButton gestionDatos;
    private JButton salir;

    public VentanaPrincipal() {

        setTitle("Ventana Principal");
        setSize(400, 300);
        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE); // La X no cierra la ventana directamente. Así podemos controlar qué pasa al salir.
        setLocationRelativeTo(null);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) { // Al cerrar la ventana principal, pregunta si quieres salir y cierra la conexión con la base de datos si confirmas
                Conexion.getInstance().cerrarConexion(); // Cierra la conexión con la base de datos al cerrar la ventana principal
                System.exit(0);
            }
        });
        inicializarComponentes();
    }

    private void inicializarComponentes() {

        panel.setLayout(new GridLayout(3, 1)); //Panel de 3 filas y 1 columna para que los componentes se vean ordenados
        gestionBd = new JButton("Gestión de Base de Datos"); //Botón para abrir la ventana de gestión de la base de datos
        gestionDatos = new JButton("Gestión de Datos"); //Botón para abrir la ventana de gestión de datos
        salir = new JButton("Salir");

        panel.add(gestionBd);
        panel.add(gestionDatos);
        panel.add(salir);

        add(panel);
        gestionBd.addActionListener(e -> {
            try{
                new VentanaOperacionesBD().setVisible(true); //Abre la ventana de gestión de la base de datos
            } catch (Exception ex) {
                EntradaDatos.getInstance().mostrarError("Error al abrir la ventana de gestión de la base de datos: " + ex.getMessage());
            }
        });
        gestionDatos.addActionListener(e -> {
            try{
                new VentanaGestionDatos().setVisible(true); //Abre la ventana de gestión de datos
            } catch (Exception ex) {
                EntradaDatos.getInstance().mostrarError("Error al abrir la ventana de gestión de datos: " + ex.getMessage());
            }
        });
        salir.addActionListener(e -> {
            if (EntradaDatos.getInstance().confirmar("¿Estás seguro de que quieres salir?")) {
                Conexion.getInstance().cerrarConexion(); // Cierra la conexión con la base de datos al cerrar la ventana principal
                System.exit(0);
            }
        });
    }
}