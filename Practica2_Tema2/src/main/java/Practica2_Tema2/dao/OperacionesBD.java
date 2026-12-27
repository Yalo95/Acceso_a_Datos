package Practica2_Tema2.dao;

import Practica2_Tema2.conexion.Conexion;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.sql.*;
import java.util.List;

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
    //Ejecuta cualquier consulta SELECT que reciba y devuelve el resultado como texto, para mostrarlo por pantalla.
    public String muestraQuery(String sql) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try(Statement stmt = connection.createStatement(); //Ejecuta el sql recibido
            ResultSet rs = stmt.executeQuery(sql)){ //Guarda las filas del resultado
            ResultSetMetaData rsmd = rs.getMetaData(); //Nos da información sobre el resultado, como el número de columnas etc

            String resultado = "";
            for (int i = 1; i <= rsmd.getColumnCount(); i++) { //Recorremos las columnas y le añadimos a cada una el nombre de cabecera
                resultado += rsmd.getColumnLabel(i) + " | "; //Se usa el getColumnLabel para que respete los alias como AS p.e
            }
            resultado +=  "\n";
            while(rs.next()) { //Recorremos las filas una a una
                for (int i = 1; i <= rsmd.getColumnCount(); i++){
                   resultado += rs.getString(i) + " | "; //Le añadimos el valor a cada fila, usando getString para convertir a texto cualquier tipo(numero, fecha...)
                }
                resultado +=  "\n";
            }
            return resultado;
        }
    }
    //Ejecuta un SELECT con parámetros (?) y devuelve su resultado como texto.
    public String muestraQuery(String sql, List<Object> parametros) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();

        try(PreparedStatement pstmt = connection.prepareStatement(sql)){ //Prepara las consultas con su huecos ?
            //Rellena cada ? con su valor de la lista (la lista empieza en 0 y los ? en 1)
            for (int i = 0; i < parametros.size(); i++) { //Recorremos las columnas y le añadimos a cada una el nombre de cabecera
                if (parametros.get(i) instanceof Integer) { //Usa setInt si el parámetro es un número y setString si no.
                    pstmt.setInt(i + 1, (Integer) parametros.get(i));
                }else {
                    pstmt.setString(i + 1, parametros.get(i).toString());
                }
            }
            String resultado = "";
            try(ResultSet rs = pstmt.executeQuery()){
                ResultSetMetaData rsmd = rs.getMetaData();
                for (int i = 1; i <= rsmd.getColumnCount(); i++) { //Recorremos las columnas y le añadimos a cada una el nombre de cabecera
                    resultado += rsmd.getColumnLabel(i) + " | "; //Se usa el getColumnLabel para que respete los alias como AS p.e
                }
                resultado +=  "\n";
                while(rs.next()) { //Recorremos las filas una a una
                    for (int i = 1; i <= rsmd.getColumnCount(); i++){
                        resultado += rs.getString(i) + " | "; //Le añadimos el valor a cada fila, usando getString para convertir a texto cualquier tipo(numero, fecha...)
                    }
                    resultado +=  "\n";
                }
            }
            return resultado;
        }
    }
}
