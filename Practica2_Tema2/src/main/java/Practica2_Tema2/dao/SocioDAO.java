package Practica2_Tema2.dao;

import Practica2_Tema2.conexion.Conexion;
import Practica2_Tema2.modelo.Socio;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class SocioDAO implements DAO <Socio> {

    @Override
    public void insertar(Socio s) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try (PreparedStatement pstmt = connection.prepareStatement("INSERT INTO socio (nombre, apellidos) VALUES (?,?)")) {
            pstmt.setString(1, s.getNombre()); //Rellenamos el nombre de socio
            pstmt.setString(2, s.getApellidos());//Rellenamos el apellido de socio
            pstmt.executeUpdate();// Ejecutamos la sentencia SQL para insertar socio en la base de datos
        }
    }

    @Override
    public boolean actualizar(Socio s) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try (PreparedStatement pstmt = connection.prepareStatement("UPDATE socio SET nombre = ?, apellidos = ? WHERE id = ?")) {
            pstmt.setString(1, s.getNombre()); //Rellenamos el nombre de socio
            pstmt.setString(2, s.getApellidos()); //Rellenamos el apellido de socio
            pstmt.setInt(3, s.getId()); //Rellenamos el id de socio
            return pstmt.executeUpdate() > 0;// Ejecutamos la sentencia SQL para modificar socio en la base de datos
        }
    }

    @Override
    public boolean eliminar(int id) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try (PreparedStatement pstmt = connection.prepareStatement("DELETE FROM socio WHERE id = ?")) {
            pstmt.setInt(1, id); // Eliminamos a traves del id
            return pstmt.executeUpdate() > 0;
        }
    }

    @Override
    public Socio buscarPorId(int id) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try (PreparedStatement pstmt = connection.prepareStatement("SELECT id, nombre, apellidos FROM socio WHERE id = ?")) {
            pstmt.setInt(1, id);
            try(ResultSet rs = pstmt.executeQuery()){
                if(rs.next()){ //Buscamos por id dentro de Socio
                    return new Socio(rs.getInt("id"), rs.getString("nombre"), rs.getString("apellidos"));
                }
            }
        }
        return null; //Si no está devuelve null.
    }

    @Override
    public List<Socio> listarTodos() throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        List<Socio> socios = new ArrayList<>();

        try (PreparedStatement pstmt = connection.prepareStatement("SELECT id, nombre, apellidos FROM socio ORDER BY id");
             ResultSet rs = pstmt.executeQuery()) {
            while(rs.next()){ //Mostramos ordenados por id, la lista creada de todas los socios, mostrando su nombre y id
                socios.add(new Socio(rs.getInt("id"), rs.getString("nombre"), rs.getString("apellidos")));
            }
        }
        return socios;
    }

    public int contarAlquileres(int idSocio) throws SQLException {
        Connection connection = Conexion.getInstance().getCon();
        try(PreparedStatement pstmt = connection.prepareStatement("SELECT COUNT(*) FROM alquiler WHERE idsocio = ?")) {
            pstmt.setInt(1, idSocio); // Rellena el primer ? del SQL con el id de socio
            try(ResultSet rs = pstmt.executeQuery()){ // Guarda el resultado de la consulta
                if (rs.next()) { //Se coloca en la fila indicada
                    return rs.getInt(1); //El count no tiene nombre de columna, por eso se lee por su posicion
                }
            }
        }
        return 0; //Por si no hubiese resultado devuelve 0
    }
}

