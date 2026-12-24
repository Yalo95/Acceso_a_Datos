package Practica2_Tema2.dao;

import Practica2_Tema2.conexion.Conexion;
import Practica2_Tema2.modelo.Alquiler;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AlquilerDAO implements DAO <Alquiler>{

    @Override
    public void insertar(Alquiler a) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();

        try (PreparedStatement pstmt = connection.prepareStatement("INSERT INTO alquiler (idvideojuego, idsocio, fechaalquiler) VALUES (?,?,?)")) {
            pstmt.setInt(1, a.getIdVideojuego()); //Rellenamos con el iddel videojuego
            pstmt.setInt(2, a.getIdSocio());//Rellenamos con el iddel socio
            pstmt.setTimestamp(3, Timestamp.valueOf(a.getFechaAlquiler())); //Pasamos el LocalDateTime de fechaalquiler a un valor TimeStamp
            pstmt.executeUpdate();// Ejecutamos la sentencia SQL para insertar el alquiler en la base de datos
        }
    }

    @Override
    public boolean actualizar(Alquiler a) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try (PreparedStatement pstmt = connection.prepareStatement("UPDATE alquiler SET idVideojuego = ?, idsocio = ?, fechaAlquiler = ? WHERE idAlquiler = ?")) {
            pstmt.setInt(1, a.getIdVideojuego());
            pstmt.setInt(2, a.getIdSocio());
            pstmt.setTimestamp(3, Timestamp.valueOf(a.getFechaAlquiler()));
            pstmt.setInt(4, a.getIdAlquiler());
            return pstmt.executeUpdate() > 0;// Ejecutamos la sentencia SQL para modificar el alquiler en la base de datos
        }    }

    @Override
    public boolean eliminar(int id) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try (PreparedStatement pstmt = connection.prepareStatement("DELETE FROM alquiler WHERE idAlquiler = ?")) {
            pstmt.setInt(1, id); // Eliminamos a traves del id
            return pstmt.executeUpdate() > 0;
        }    }

    @Override
    public Alquiler buscarPorId(int id) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try (PreparedStatement pstmt = connection.prepareStatement("SELECT idAlquiler, idVideojuego, idsocio, fechaAlquiler FROM alquiler WHERE idAlquiler = ?")) {
            pstmt.setInt(1, id);
            try(ResultSet rs = pstmt.executeQuery()){
                if(rs.next()){ //Buscamos por id dentro de Videojuego
                    return new Alquiler(rs.getInt("idAlquiler"), rs.getInt("idVideojuego"), rs.getInt("idSocio"), rs.getTimestamp("fechaAlquiler").toLocalDateTime());
                }
            }
        }
        return null; //Si no está devuelve null.
    }

    @Override
    public List<Alquiler> listarTodos() throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        List<Alquiler> alquileres = new ArrayList<>();

        try (PreparedStatement pstmt = connection.prepareStatement("SELECT idalquiler, idvideojuego, idsocio, fechaalquiler FROM alquiler ORDER BY idalquiler");
             ResultSet rs = pstmt.executeQuery()) {
                while(rs.next()){ //Mostramos ordenados por id, la lista creada de todos los alquileres.
                    alquileres.add(new Alquiler(rs.getInt("idAlquiler"), rs.getInt("idVideojuego"), rs.getInt("idSocio"), rs.getTimestamp("fechaalquiler").toLocalDateTime()));
                }
            }
        return alquileres;
    }
}
