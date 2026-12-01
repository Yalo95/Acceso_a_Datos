package Practica2_Tema2.conexion;

import javax.swing.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

//lee los datos de conexión (driver, url y usuario) del fichero config/alquilervideojuegos.config, para no tenerlos escritos dentro del código.
// Si mañana cambia el servidor o el usuario, solo se toca el fichero, no el programa.
// Usa el patrón singleton, así que solo existe un objeto Configuracion en todo el programa y el fichero se lee una sola vez.

public class Configuracion {

    private static final String RUTA = "config/alquilervideojuegos.config";
    private static Configuracion configuracion;
    private String driver;
    private String url;
    private String user;

    private Configuracion() {// Al ser privado, nadie puede hacer new Configuracion() desde otra clase, y eso obliga a pasar por getInstance()

        Properties properties = new Properties(); //objeto Properties que sabe leer ficheros con formato clave=valor
        try(FileInputStream fis = new FileInputStream(RUTA)){
            properties.load(fis);
            this.driver = properties.getProperty("driver");
            this.url = properties.getProperty("url"); //Carga el contenido y saca cada valor por su clave ("driver", "url", "user").
            this.user = properties.getProperty("user");
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al leer el archivo de configuración: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } //Aqui sacamos el error de la excepcion a traves del JOptionPane, para que el usuario vea el error en una ventana emergente y no en la consola.
    }
    public static Configuracion getInstance() { //getInstance() es la única forma de obtener la configuración. La primera vez que se llama, la instancia es null y la crea.
        // Las siguientes veces devuelve la misma que ya existe.
        if(configuracion == null) {
            configuracion = new Configuracion();
        }
        return configuracion;
    }

    public String getDriver() {
        return driver;
    }

    public String getUrl() {
        return url;
    }

    public String getUser() {
        return user;
    }
}
