package Practica2_Tema2.vista;

import Practica2_Tema2.dao.OperacionesBD;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.sql.SQLException;

public class VentanaOperacionesBD extends JFrame {
    private JPanel panel = new JPanel();
    private JButton vaciarTablas;
    private JButton rellenarCategorias;
    private JButton cargarScript;
    private JButton volver;
    OperacionesBD operacionesBD = new OperacionesBD();


    public VentanaOperacionesBD() {
        setTitle("Ventana Operaciones Base de Datos");
        setSize(400, 300);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        inicializarComponentes();
    }
    private void inicializarComponentes() {

        panel.setLayout(new GridLayout(4, 1)); //Panel de 4 filas y 1 columna para que los componentes se vean ordenados
        vaciarTablas = new JButton("Vaciar todas las tablas"); //Botón para vaciar todas las tablas de la base de datos
        rellenarCategorias = new JButton("Rellenar categorías por defecto"); //Botón para rellenar la tabla de categorías con los valores por defecto
        cargarScript = new JButton("Cargar fichero script SQL"); //Botón para cargar un fichero script SQL que contenga sentencias INSERT, UPDATE o DELETE
        volver = new JButton("Volver al menú principal"); //Botón para volver al menú principal, cierra la ventana actual y vuelve a la ventana principal

        panel.add(vaciarTablas);
        panel.add(rellenarCategorias);
        panel.add(cargarScript);
        panel.add(volver);
        add(panel);

        vaciarTablas.addActionListener(e -> {
            if(EntradaDatos.getInstance().confirmar("¿Estás seguro de que quieres vaciar todas las tablas?")) {
                try {
                    operacionesBD.vaciarTablas(); //Llama al método vaciarTablas() de la clase OperacionesBD para vaciar todas las tablas de la base de datos
                    EntradaDatos.getInstance().mostrarMensaje("Se han vaciado todas las tablas correctamente");
                } catch (SQLException ex) {
                    EntradaDatos.getInstance().mostrarError("Error al vaciar las tablas: " + ex.getMessage());
                }
            }
        });
        rellenarCategorias.addActionListener(e -> {
            try{
                operacionesBD.defaultCategorias(); //Llama al método defaultCategorias() de la clase OperacionesBD para rellenar la tabla de categorías con los valores por defecto
                EntradaDatos.getInstance().mostrarMensaje("Se han rellenado las categorías correctamente");
            } catch (SQLException ex) {
                EntradaDatos.getInstance().mostrarError("Error al rellenar las categorías: " + ex.getMessage());
            }
        });
        cargarScript.addActionListener(e -> {
            try{
                operacionesBD.ejecutarScript("scripts/datos.sql"); //Llama al método ejecutarScript() de la clase OperacionesBD para ejecutar el script SQL que se encuentra en la ruta especificada
                EntradaDatos.getInstance().mostrarMensaje("Se ha ejecutado el script correctamente");
            } catch (SQLException ex) {
                EntradaDatos.getInstance().mostrarError("Error al ejecutar el script: " + ex.getMessage());
            }catch (IOException ex) {
                EntradaDatos.getInstance().mostrarError("No se puede encontrar el script: " + ex.getMessage());
            }
        });
        volver.addActionListener(e -> {
            dispose(); // Cierra la ventana y vuelve al menú principal
        });
    }
}
