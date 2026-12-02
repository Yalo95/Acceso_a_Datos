package Practica2_Tema2.vista;

import Practica2_Tema2.conexion.Conexion;
import Practica2_Tema2.conexion.Configuracion;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;

//Esta es la primera ventana del programa. Pide usuario y contraseña y comprueba si son válidos intentando conectar con la base de datos.
// Solo si la conexión funciona se abre el menú principal

public class VentanaLogin extends JFrame {

    private JPanel panel = new JPanel();
    private JLabel textoUsuario;
    private JLabel textoPassword;
    private JButton login;
    private JButton salir;


    public VentanaLogin()  {

        setTitle("Acceso al sistema");
        setSize(400, 200); // Con esto establecemos el tamaño de la ventana
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Con esto hacemos que al cerrar la ventana se cierre la aplicación
        setLocationRelativeTo(null); //Con esto centramos la ventana en la pantalla
        inicializarComponentes();
    }
    private void inicializarComponentes(){

        panel.setLayout(new GridLayout(3, 2)); //Panel de 3 filas y 2 columnas para que los componentes se vean ordenados
        textoUsuario = new JLabel("Usuario: ");
        JTextField usuario = new JTextField(Configuracion.getInstance().getUser()); //Para introducir el usuario, se inicializa con el valor por defecto del archivo de configuración
        textoPassword = new JLabel("Password: ");
        JPasswordField password = new JPasswordField(""); // JPasswordField para que se vean puntos mientras escribes la contraseña
        login = new JButton("Entrar");
        salir = new JButton("Salir");

        panel.add(textoUsuario);
        panel.add(usuario);
        panel.add(textoPassword);
        panel.add(password);
        panel.add(login);
        panel.add(salir);

        add(panel); //Añadimos el panel a la ventana, junto con todos los componentes que contiene
        //Un evento para el boton de login y otro para el de salir. El de login intenta conectar con la base de datos con el usuario y contraseña introducidos,
        // y si funciona abre la ventana principal. El de salir cierra la ventana y termina la aplicación.
        login.addActionListener(e -> {
            if(usuario.getText().isEmpty() || password.getText().isEmpty()){ //El getText() de password se podria cambiar por un getPassword(),
                // ya que es mejor opcion porque devuelve un char[] y no un String, haciendolo mas seguro porque puede permanecer en memoria menos tiempo.
                EntradaDatos.getInstance().mostrarError("Usuario o contraseña vacíos"); //Si el usuario o la contraseña están vacíos, muestra el mensaje de error de EntradaDatos y no intenta conectar
                return;
            }
            try {
                Conexion.conectar(usuario.getText(), password.getText());
                EntradaDatos.getInstance().mostrarMensaje("Login correcto");
                dispose(); // Cierra la ventana de login
                new VentanaPrincipal().setVisible(true); //Abre la ventana principal
            }catch (SQLException ex){
                EntradaDatos.getInstance().mostrarError("Error al conectar con la base de datos: Usuario o contraseña incorrectos.");
                password.setText(""); //Para borrar la contraseña introducida y que el usuario tenga que volver a escribirla
            }catch (ClassNotFoundException ex) {
                EntradaDatos.getInstance().mostrarError("Error al encontrar el driver de la base de datos: " + ex.getMessage());
            }
        });
        salir.addActionListener(e -> {
            dispose(); // Cierra la ventana y sale de la aplicación
        });
    }
}
