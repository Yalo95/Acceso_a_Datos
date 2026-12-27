package Practica2_Tema2.vista;

import Practica2_Tema2.dao.OperacionesBD;

import javax.swing.*;
import java.sql.SQLException;
import java.util.List;

public class GestionConsultas {
    OperacionesBD operacionesBD = new OperacionesBD();
    GestionCategorias categorias = new GestionCategorias();

    public void mostrarMenu(){
        String[] opciones = {"Alquileres actuales", "Videojuegos por Categorías"};
        int opcion = JOptionPane.showOptionDialog(null, "¿Qué quieres hacer?", "Consultas", JOptionPane.DEFAULT_OPTION,
                JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

        switch (opcion) {
            case 0:
                alquileresActuales();
                break;
            case 1:
                videojuegosCategoria();
                break;
        }
    }
    //Metodo para realizar la consulta y mostrar los alquileres
    private void alquileresActuales() {
        String sql = "SELECT v.id, v.titulo, v.plataforma, v.desarrolladora, c.nombre AS categoria, s.nombre AS nombreSocio, s.apellidos, a.fechaAlquiler FROM alquiler a JOIN videojuego v ON a.idVideojuego = v.id JOIN categoria c ON v.categoria = c.id JOIN socio s ON a.idsocio = s.id ORDER BY v.desarrolladora";
        try{
           String resultadoConsulta = operacionesBD.muestraQuery(sql);
           EntradaDatos.getInstance().mostrarMensaje(resultadoConsulta);
        } catch (SQLException e) {
            EntradaDatos.getInstance().mostrarError("Se ha producido un error: " + e.getMessage());
        }
    }
    //Metodo para realizar la consulta y mostrar los videojuegos pidiéndole la categoría
    private void videojuegosCategoria() {
        categorias.listarCategorias();
        Integer idCategoria = EntradaDatos.getInstance().leerEntero("Id de la categoría");
        if (idCategoria == null){
            return;
        }
        String sql = "SELECT v.id, v.titulo, v.plataforma, v.desarrolladora, c.nombre AS categoria FROM videojuego v JOIN categoria c ON v.categoria = c.id WHERE v.categoria = ?";
        try {
            String resultadoConsulta = operacionesBD.muestraQuery(sql, List.of(idCategoria)); //Usamos el listof para crear una lista a partir del elemento que se le pasa
            EntradaDatos.getInstance().mostrarMensaje(resultadoConsulta);

        } catch (SQLException e) {
            EntradaDatos.getInstance().mostrarError("Se ha producido un error: " + e.getMessage());
        }
    }
}
