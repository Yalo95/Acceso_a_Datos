package Practica2_Tema2.dao;

import java.sql.SQLException;
import java.util.List;

public interface DAO <T> {

    void insertar(T objeto) throws SQLException; //Da de alta un objeto en la base de datos.

    boolean actualizar(T objeto) throws SQLException; // Modifica; el id va dentro del objeto.

    boolean eliminar(int id) throws SQLException; // Borra por id.

    T buscarPorId(int id) throws SQLException; // Devuelve el objeto, o null si no existe.

    List<T> listarTodos() throws SQLException; // Devuelve una lista con todos los registros de la tabla
}
