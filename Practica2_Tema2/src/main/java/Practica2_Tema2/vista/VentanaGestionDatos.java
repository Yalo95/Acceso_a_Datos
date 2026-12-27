package Practica2_Tema2.vista;

import javax.swing.*;
import java.awt.*;

public class VentanaGestionDatos extends JFrame {

    private JPanel panel = new JPanel();


    public VentanaGestionDatos()  {
        setTitle("Ventana Gestión de Datos");
        setSize(400, 300);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        inicializarComponentes();
    }
    private void inicializarComponentes() {

        panel.setLayout(new GridLayout(6, 1)); //Panel de 6 filas y 1 columna para que los componentes se vean ordenados
        JButton socios = new JButton("Socios");
        JButton videojuegos = new JButton("Videojuegos");
        JButton categorias = new JButton("Categorías");
        JButton alquileres = new JButton("Alquileres");
        JButton consultas = new JButton("Consultas");
        JButton volver = new JButton("Volver al menú principal");


        panel.add(socios);
        panel.add(videojuegos);
        panel.add(categorias);
        panel.add(alquileres);
        panel.add(consultas);
        panel.add(volver);
        add(panel);

        //****CATEGORIAS****//
        categorias.addActionListener(e -> {
            new GestionCategorias().mostrarMenu();
        });
        //****SOCIOS****//
        socios.addActionListener(e -> {
            new GestionSocios().mostrarMenu();
        });
        //****VIDEOJUEGOS****//
        videojuegos.addActionListener(e -> {
            new GestionVideojuegos().mostrarMenu();
        });
        //****ALQUILERES****//
        alquileres.addActionListener(e -> {
            new GestionAlquileres().mostrarMenu();
        });
        //****ALQUILERES****//
        consultas.addActionListener(e -> {
            new GestionConsultas().mostrarMenu();
        });
        //****BOTÓN DE VOLVER AL MENÚ PRINCIPAL****//
        volver.addActionListener(e -> {
            dispose(); // Cierra la ventana y vuelve al menú principal
        });
    }
}

