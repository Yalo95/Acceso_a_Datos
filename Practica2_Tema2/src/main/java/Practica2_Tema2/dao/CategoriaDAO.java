package Practica2_Tema2.dao;

import Practica2_Tema2.conexion.Conexion;
import Practica2_Tema2.modelo.Categoria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO implements DAO <Categoria> {

    @Override
    public void insertar(Categoria c) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try (PreparedStatement pstmt = connection.prepareStatement("INSERT INTO categoria (nombre) VALUES (?)")) {
                pstmt.setString(1, c.getNombre()); //Rellenamos el nombre de la categoría
                pstmt.executeUpdate();// Ejecutamos la sentencia SQL para insertar la categoría en la base de datos
        }
    }

    @Override
    public boolean actualizar(Categoria c) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try (PreparedStatement pstmt = connection.prepareStatement("UPDATE categoria SET nombre = ? WHERE id = ?")) {
            pstmt.setString(1, c.getNombre()); //Rellenamos el nombre de la categoría
            pstmt.setInt(2,c.getId());//Rellenamos el id de la categoría
            return pstmt.executeUpdate() > 0;// Ejecutamos la sentencia SQL para modificar la categoría en la base de datos
        }
    }

    @Override
    public boolean eliminar(int id) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try (PreparedStatement pstmt = connection.prepareStatement("DELETE FROM categoria WHERE id = ?")) {
            pstmt.setInt(1, id); // Eliminamos a traves del id
            return pstmt.executeUpdate() > 0;
        }
    }

    @Override
    public Categoria buscarPorId(int id) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try (PreparedStatement pstmt = connection.prepareStatement("SELECT id, nombre FROM categoria WHERE id = ?")) {
            pstmt.setInt(1, id);
            try(ResultSet rs = pstmt.executeQuery()){
               if(rs.next()){ //Buscamos por id dentro de la categoria
                 return new Categoria(rs.getInt("id"), rs.getString("nombre"));
               }
            }
        }
        return null; //Si no está devuelve null.
    }

    @Override
    public List<Categoria> listarTodos() throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        List<Categoria> categorias = new ArrayList<>();

        try (PreparedStatement pstmt = connection.prepareStatement("SELECT id, nombre FROM categoria ORDER BY id");
        ResultSet rs = pstmt.executeQuery()) {
            while(rs.next()){ //Mostramos ordenados por id, la lista creada de todas las categorias, mostrando su nombre y id
                categorias.add(new Categoria(rs.getInt("id"), rs.getString("nombre")));
            }
        }
        return categorias;
    }
    //Contamos los videojuegos de una categoría para avisar antes de borrarla,
    // porque el ON DELETE CASCADE los borraría sin avisar.
    public int contarVideojuegos(int idCategoria) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try(PreparedStatement pstmt = connection.prepareStatement("SELECT COUNT(*) FROM videojuego WHERE categoria = ?")) {
            pstmt.setInt(1, idCategoria); // Rellena el primer ? del SQL con el id de la categoría
            try(ResultSet rs = pstmt.executeQuery()){ // Guarda el resultado de la consulta
                if (rs.next()) { //Se coloca en la fila indicada
                    return rs.getInt(1); //El count no tiene nombre de columna, por eso se lee por su posicion
                }
            }
        }
        return 0; //Por si no hubiese resultado devuelve 0
    }
}
