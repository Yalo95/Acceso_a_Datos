package Practica2_Tema2;

import Practica2_Tema2.conexion.Conexion;
import Practica2_Tema2.conexion.Configuracion;

import java.sql.SQLException;

public class MainSwing {
    public static void main(String[] args) {
        try {
            Conexion.conectar("alquilervideojuegos","rent25");
            System.out.println("Conectado a la base de datos correctamente.");
            Conexion.getInstance().cerrarConexion();
        } catch (SQLException | ClassNotFoundException e) {
            System.err.println("Error al conectar con la base de datos: " + e.getMessage());
        }
    }
}
