package Practica2_Tema2.conexion;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    private static Conexion conexion; // Guarda la única instancia de la clase. Es null hasta que el usuario hace login correctamente.
    private Connection con;

    private Conexion(String user, String password) throws ClassNotFoundException, SQLException { //Privado para que solo se pueda crear a traves de conectar()

        String driver = Configuracion.getInstance().getDriver();
        String url = Configuracion.getInstance().getUrl();

        Class.forName(driver); // Carga en memoria la clase del driver de MariaDB, para que JDBC sepa cómo hablar con ese tipo de base de datos.
        con = DriverManager.getConnection(url,user, password); // Abre la conexión con la url, el usuario y la contraseña.
    }
    public Connection getCon() { // Devuelve la conexión para que los Dao puedan usarla despues.
        return con;
    }
    public static void conectar (String user, String password) throws SQLException, ClassNotFoundException { //Metodo para crear la conexion con la base de datos
        if (conexion == null){
            conexion = new Conexion(user,password); // Crea la conexion si aun no existe, con el usuario y password que le pasemos.
        }
    }
    public static Conexion getInstance(){ //Metodo para obtener la instancia de la conexion ya creada.
        return conexion; // Se usa despues de un Login correcto, para obtener la contraseña y el password
    }
    public void cerrarConexion() {
        try{
            if(con != null && !con.isClosed()){
                con.close();
            }
        } catch (SQLException e) {
            System.err.println("Error al cerrar la conexión: " + e.getMessage());
        }
    }
}
