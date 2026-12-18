package Practica2_Tema2.vista;

import Practica2_Tema2.dao.CategoriaDAO;
import Practica2_Tema2.dao.SocioDAO;
import Practica2_Tema2.modelo.Categoria;
import Practica2_Tema2.modelo.Socio;

import javax.swing.*;
import java.awt.*;
import java.sql.SQLException;
import java.util.List;

public class VentanaGestionDatos extends JFrame {
    private JPanel panel = new JPanel();
    CategoriaDAO categoriaDAO = new CategoriaDAO();
    SocioDAO socioDAO = new SocioDAO();

    public VentanaGestionDatos()  {
        setTitle("Ventana Gestión de Datos");
        setSize(400, 300);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        inicializarComponentes();
    }
    private void inicializarComponentes() {

        panel.setLayout(new GridLayout(6, 1)); //Panel de 6 filas y 1 columna para que los componentes se vean ordenados
        JButton socios = new JButton("Socios");
        JButton videojuegos = new JButton("Videojuegos");
        JButton categorias = new JButton("Categorías");
        JButton alquileres = new JButton("Alquileres");
        JButton consultas = new JButton("Consultas");
        JButton volver = new JButton("Volver al menú principal");


        panel.add(socios);
        panel.add(videojuegos);
        panel.add(categorias);
        panel.add(alquileres);
        panel.add(consultas);
        panel.add(volver);
        add(panel);
        //****CATEGORIAS****//
        categorias.addActionListener(e -> {
            String[] opciones = {"Alta Categorías", "Modificar Categorías", "Eliminar Categorías", "Listar Categorías"};
            int opcion = JOptionPane.showOptionDialog(null, "¿Qué quieres hacer?", "Categorías", JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

            switch (opcion) {
                case 0:
                    altaCategorias();
                    break;
                case 1:
                    modificarCategorias();
                    break;
                case 2:
                    eliminarCategorias();
                    break;
                case 3:
                    listarCategorias();
                    break;
            }
        });
        //****SOCIOS****//
        socios.addActionListener(e -> {
            String[] opciones = {"Alta Socios", "Modificar Socios", "Eliminar Socios", "Listar Socios"};
            int opcion = JOptionPane.showOptionDialog(null, "¿Qué quieres hacer?", "Socios", JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);

            switch (opcion) {
                case 0:
                    altaSocios();
                    break;
                case 1:
                    modificarSocios();
                    break;
                case 2:
                    eliminarSocios();
                    break;
                case 3:
                    listarSocios();
                    break;
            }
        });
        //****VIDEOJUEGOS****//


        //****ALQUILER****//

        volver.addActionListener(e -> {
            dispose(); // Cierra la ventana y vuelve al menú principal
        });
    }
    //***********CATEGORIAS**********
    private void altaCategorias() {
        String nombreNuevaCategoria = EntradaDatos.getInstance().leerTexto("Nombre de la nueva categoría");
        if (nombreNuevaCategoria == null){
            return;
        }
        try{
            categoriaDAO.insertar(new Categoria(0,nombreNuevaCategoria));
            EntradaDatos.getInstance().mostrarMensaje("Nueva categoría añadida correctamente.");
        } catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("La categoria no se pudo añadir correctamente: " + e.getMessage());
        }
    }
    private void modificarCategorias() {
        listarCategorias(); //Para que el usuario vea los ids de las distintas categorias
        Integer id = EntradaDatos.getInstance().leerEntero("Id de la categoría que quiera modificar");
        if (id == null){
            return; //Para asegurar que no se rompa el programa si el id introducido es null
        }
        try {
            Categoria c = categoriaDAO.buscarPorId(id);
            if (c == null) {
                EntradaDatos.getInstance().mostrarError("No existe ninguna categoría con ese id");
                return;
            }
            String nuevoNombre = EntradaDatos.getInstance().leerTexto("Nuevo nombre(actual: " + c.getNombre() +
                    ")");
            if (nuevoNombre == null) {
                return;
            } else {
                c.setNombre(nuevoNombre);
                categoriaDAO.actualizar(c);
                EntradaDatos.getInstance().mostrarMensaje("La modificación de la categoría ha sido realizada con éxito");
            }
        }catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("La categoría no se pudo modificar correctamente: " + e.getMessage());
        }
    }
    //Comprueba si la categoría tiene videojuegos, informa al usuario y pide confirmación antes de borrar
    private void eliminarCategorias() {
        listarCategorias(); //Para que el usuario vea los ids de las distintas categorias
        Integer idCategoriaEliminar = EntradaDatos.getInstance().leerEntero("Id de la categoría que desea eliminar");
        try{
            if (idCategoriaEliminar == null){
                EntradaDatos.getInstance().mostrarError("Debe introducir el id de la categoría que quiere eliminar");
                return;
            }
            Categoria categoriaBorrar = categoriaDAO.buscarPorId(idCategoriaEliminar);
            if (categoriaBorrar == null) {
                EntradaDatos.getInstance().mostrarError("No existe la categoría que quiere eliminar");
                return;
            }
            int numeroVideojuegos = categoriaDAO.contarVideojuegos(categoriaBorrar.getId());
            boolean pregunta;
            if (numeroVideojuegos > 0){
                pregunta = EntradaDatos.getInstance().confirmar("La categoría " + categoriaBorrar.getNombre() + " tiene " + numeroVideojuegos +
                        " videojuegos. Se borrarán también ellos y sus alquileres. ¿Continuar?");
            } else{
                pregunta = EntradaDatos.getInstance().confirmar("¿Está seguro que quiere eliminar la categoría " + categoriaBorrar.getNombre() + "?");
            }
            if (!pregunta) { //Si no ha confirmado no hace nada
                return;
            }
            categoriaDAO.eliminar(idCategoriaEliminar);
            EntradaDatos.getInstance().mostrarMensaje("Categoría " + categoriaBorrar.getNombre() + " eliminada con éxito.");
        } catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("La categoria no se pudo eliminar correctamente: " + e.getMessage());
        }
    }
    //Sacamos una lista con los id y los nombres de las categorias.
    private void listarCategorias() {
        try {
            List <Categoria> categoriaList = categoriaDAO.listarTodos();
            if (categoriaList.isEmpty()) {
                EntradaDatos.getInstance().mostrarMensaje("No hay categorías");
            }else {
                String nombresCategorias = "";
                for (int i = 0; i < categoriaList.size(); i++){
                    nombresCategorias += categoriaList.get(i).getId() + " - " + categoriaList.get(i).getNombre() +
                    "\n";
                }
                EntradaDatos.getInstance().mostrarMensaje("Resultado: " + nombresCategorias);
            }
        }catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("Error al listar las categorias: " + e.getMessage());
        }
    }
    //***********SOCIOS**********
    private void altaSocios() {
        String nombreNuevoSocio = EntradaDatos.getInstance().leerTexto("Nombre del nuevo socio");
        String apellidoNuevoSocio = EntradaDatos.getInstance().leerTexto("Apellido del nuevo socio");
        if (nombreNuevoSocio == null || apellidoNuevoSocio == null){
            return;
        }
        try{
            socioDAO.insertar(new Socio(0, nombreNuevoSocio, apellidoNuevoSocio));
            EntradaDatos.getInstance().mostrarMensaje("Nuevo socio añadido correctamente.");
        } catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("El socio no se pudo añadir correctamente: " + e.getMessage());
        }
    }
    private void modificarSocios() {
        listarSocios(); //Para que el usuario vea los ids de las distintos socios
        Integer id = EntradaDatos.getInstance().leerEntero("Id del socio que quiera modificar");
        if (id == null){
            return; //Para asegurar que no se rompa el programa si el id introducido es null
        }
        try {
            Socio s = socioDAO.buscarPorId(id);
            if (s == null) {
                EntradaDatos.getInstance().mostrarError("No existe ningún socio con ese id");
                return;
            }
            String nombreSocioModificado = EntradaDatos.getInstance().leerTexto("Nuevo nombre(actual: " + s.getNombre() + ")");
            String apellidoSocioModificado = EntradaDatos.getInstance().leerTexto("Nuevos apellidos(actual: " + s.getApellidos() + ")");
            if (nombreSocioModificado == null || apellidoSocioModificado == null) {
                return;
            } else {
                s.setNombre(nombreSocioModificado);
                s.setApellidos(apellidoSocioModificado);
                socioDAO.actualizar(s);
                EntradaDatos.getInstance().mostrarMensaje("La modificación del socio ha sido realizada con éxito");
            }
        }catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("El socio no se pudo modificar correctamente: " + e.getMessage());
        }
    }
    //Comprueba si el socio tiene alquileres, informa al usuario y pide confirmación antes de borrar
    private void eliminarSocios() {
        listarSocios(); //Para que el usuario vea los ids de las distintos socios
        Integer idSocioEliminar = EntradaDatos.getInstance().leerEntero("Id del socio que desea eliminar");
        try{
            if (idSocioEliminar == null){
                EntradaDatos.getInstance().mostrarError("Debe introducir el id del socio que quiere eliminar");
                return;
            }
            Socio socioBorrar = socioDAO.buscarPorId(idSocioEliminar);
            if (socioBorrar == null) {
                EntradaDatos.getInstance().mostrarError("No existe el socio que quiere eliminar");
                return;
            }
            int numeroAlquileres = socioDAO.contarAlquileres(socioBorrar.getId());
            boolean pregunta;
            if (numeroAlquileres > 0){
                pregunta = EntradaDatos.getInstance().confirmar("El socio " + socioBorrar.getNombre() + " tiene " + numeroAlquileres +
                        " alquileres. Se borrarán también ellos. ¿Continuar?");
            } else{
                pregunta = EntradaDatos.getInstance().confirmar("¿Está seguro que quiere eliminar el socio " + socioBorrar.getNombre() + "?");
            }
            if (!pregunta) { //Si no ha confirmado no hace nada
                return;
            }
            socioDAO.eliminar(idSocioEliminar);
            EntradaDatos.getInstance().mostrarMensaje("Socio " + socioBorrar.getNombre() + " eliminado con éxito.");
        } catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("El socio no se pudo eliminar correctamente: " + e.getMessage());
        }
    }
    //Sacamos una lista con los id, nombres y apellidos de los socios.
    private void listarSocios() {
        try {
            List <Socio> sociosList = socioDAO.listarTodos();
            if (sociosList.isEmpty()) {
                EntradaDatos.getInstance().mostrarMensaje("No hay socios");
            }else {
                String datoSocios = "";
                for (int i = 0; i < sociosList.size(); i++){
                    datoSocios += sociosList.get(i).getId() + " - " + sociosList.get(i).getNombre() +
                            " - " + sociosList.get(i).getApellidos() + "\n";
                }
                EntradaDatos.getInstance().mostrarMensaje("Resultado: " + datoSocios);
            }
        }catch (SQLException e){
            EntradaDatos.getInstance().mostrarError("Error al listar los datos de los socios: " + e.getMessage());
        }
    }


    //***********VIDEOJUEGOS**********



    //***********ALQUILERES**********

}

