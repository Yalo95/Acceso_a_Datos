package Practica2_Tema2.dao;

import Practica2_Tema2.conexion.Conexion;
import Practica2_Tema2.modelo.Videojuego;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class VideojuegoDAO implements  DAO<Videojuego>{

    @Override
    public void insertar(Videojuego v) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try (PreparedStatement pstmt = connection.prepareStatement("INSERT INTO videojuego (titulo, plataforma, desarrolladora, categoria) VALUES (?,?,?,?)")) {
            pstmt.setString(1, v.getTitulo()); //Rellenamos el titulo
            pstmt.setString(2, v.getPlataforma());//Rellenamos la plataforma
            pstmt.setString(3, v.getDesarrolladora());
            pstmt.setInt(4,v.getCategoria());
            pstmt.executeUpdate();// Ejecutamos la sentencia SQL para insertar el videojuego en la base de datos
        }
    }

    @Override
    public boolean actualizar(Videojuego v) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try (PreparedStatement pstmt = connection.prepareStatement("UPDATE videojuego SET titulo = ?, plataforma = ?, desarrolladora = ?, categoria = ? WHERE id = ?")) {
            pstmt.setString(1, v.getTitulo()); //Rellenamos el titulo
            pstmt.setString(2, v.getPlataforma());//Rellenamos la paltaforma
            pstmt.setString(3, v.getDesarrolladora());
            pstmt.setInt(4, v.getCategoria());
            pstmt.setInt(5, v.getId()); //Rellenamos el id del videojuego
            return pstmt.executeUpdate() > 0;// Ejecutamos la sentencia SQL para modificar el videojuego en la base de datos
        }
    }

    @Override
    public boolean eliminar(int id) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try (PreparedStatement pstmt = connection.prepareStatement("DELETE FROM videojuego WHERE id = ?")) {
            pstmt.setInt(1, id); // Eliminamos a traves del id
            return pstmt.executeUpdate() > 0;
        }
    }

    @Override
    public Videojuego buscarPorId(int id) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try (PreparedStatement pstmt = connection.prepareStatement("SELECT id, titulo, plataforma, desarrolladora, categoria FROM videojuego WHERE id = ?")) {
            pstmt.setInt(1, id);
            try(ResultSet rs = pstmt.executeQuery()){
                if(rs.next()){ //Buscamos por id dentro de Videojuego
                    return new Videojuego(rs.getInt("id"), rs.getString("titulo"), rs.getString("plataforma"), rs.getString("desarrolladora"), rs.getInt("categoria"));
                }
            }
        }
        return null; //Si no está devuelve null.
    }

    @Override
    public List<Videojuego> listarTodos() throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        List<Videojuego> videojuegos = new ArrayList<>();

        try (PreparedStatement pstmt = connection.prepareStatement("SELECT id, titulo, plataforma, desarrolladora, categoria FROM videojuego ORDER BY id");
             ResultSet rs = pstmt.executeQuery()) {
            while(rs.next()){ //Mostramos ordenados por id, la lista creada de todos los videojuegos, mostrando sus datos.
                videojuegos.add(new Videojuego(rs.getInt("id"), rs.getString("titulo"), rs.getString("plataforma"), rs.getString("desarrolladora"), rs.getInt("categoria")));
            }
        }
        return videojuegos;
    }

    public int contarAlquileres(int idVideojuego) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try(PreparedStatement pstmt = connection.prepareStatement("SELECT COUNT(*) FROM alquiler WHERE idvideojuego = ?")) {
            pstmt.setInt(1, idVideojuego); // Rellena el primer ? del SQL con el id del videojuego
            try(ResultSet rs = pstmt.executeQuery()){ // Guarda el resultado de la consulta
                if (rs.next()) { //Se coloca en la fila indicada
                    return rs.getInt(1); //El count no tiene nombre de columna, por eso se lee por su posicion
                }
            }
        }
        return 0; //Por si no hubiese resultado devuelve 0
    }
}
