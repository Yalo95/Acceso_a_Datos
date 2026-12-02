package Practica2_Tema2.dao;

import Practica2_Tema2.conexion.Conexion;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;

public class OperacionesBD {
    private static final String[] CATEGORIAS = {"Acción", "Aventura", "Deportes", "Estrategia", "Rol (RPG)", "Simulación",
            "Carreras", "Puzzle", "Terror"};
    public void vaciarTablas() throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try (Statement stmt = connection.createStatement() ){// Crea un Statement para ejecutar las sentencias SQL

            int borrarAlquiler = stmt.executeUpdate("DELETE FROM alquiler");
            int borrarVideojuego = stmt.executeUpdate("DELETE FROM videojuego");
            int borrarSocio = stmt.executeUpdate("DELETE FROM socio");
            int borrarCategoria = stmt.executeUpdate("DELETE FROM categoria");
            // Vaciamos por orden las tablas, primero las que tienen clave externa
        }
    }
    public void defaultCategorias() throws SQLException { //Rellenamos la tabla categoria con los valores por defecto
        Connection connection = Conexion.getInstance().getCon();
        try (PreparedStatement pstmt = connection.prepareStatement("INSERT INTO categoria (id, nombre) VALUES (?, ?)")) {
            for (int i = 0; i < CATEGORIAS.length; i++) {
                pstmt.setInt(1, i + 1); //Rellenamos el id de la categoría
                pstmt.setString(2, CATEGORIAS[i]); //Rellenamos el nombre de la categoría
                pstmt.executeUpdate();// Ejecutamos la sentencia SQL para insertar la categoría en la base de datos
            }
        }
    }
    public void ejecutarScript (String file) throws SQLException, IOException {
        Connection connection = Conexion.getInstance().getCon();
        connection.setAutoCommit(false); // Desactivamos el autocommit para que podamos hacer rollback si hay un error
        try{ // Controla la transacción
            try(BufferedReader br = new BufferedReader(new FileReader(file)); Statement stmt = connection.createStatement()) { // Se encarga de cerrar el fichero y el Statement
                String linea;
                while((linea = br.readLine()) != null) {
                    linea = linea.trim(); // Eliminamos los espacios en blanco al principio y al final de la línea
                    if(linea.toUpperCase().startsWith("INSERT") || linea.toUpperCase().startsWith("UPDATE") || linea.toUpperCase().startsWith("DELETE")) { // Ignoramos las líneas vacías y los comentarios
                        if(linea.endsWith(";")) { //Comprobamos si la línea termina con un punto y coma, para asegurarnos de que es una sentencia SQL completa
                            linea = linea.substring(0, linea.length() - 1); // Quitamos el punto y coma si está presente
                        }
                        stmt.executeUpdate(linea); // Ejecutamos cada línea del script SQL
                    }
                }
            }
            connection.commit(); // Si todo ha ido bien, hacemos commit de la transacción
        } catch (Exception e) {
            connection.rollback(); // Si hay un error, hacemos rollback de la transacción
            throw e; // Lanzamos la excepción para que se pueda manejar fuera del método
        }finally {
            connection.setAutoCommit(true); // Volvemos a activar el autocommit
        }
    }
   /* public String muestraQuery(String sql){}
    public String muestraQuery(String sql, List<Object> parametros){} */
}
